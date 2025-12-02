package com.example.nguyentruonghung_1150070013_th5;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.nguyentruonghung_1150070013_th5.model.ApiResponse;
import com.example.nguyentruonghung_1150070013_th5.model.UserDto;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class M001RegisterFragment extends Fragment implements View.OnClickListener {

    private EditText edtEmail, edtPass, edtRepass;
    private Context mContext;
    private AuthApi authApi;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.m001_frg_register, container, false);
        initView(rootView);
        return rootView;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
        authApi = ApiClient.getClient().create(AuthApi.class);
    }

    private void initView(View v) {
        edtEmail = v.findViewById(R.id.edt_email);
        edtPass = v.findViewById(R.id.edt_pass);
        edtRepass = v.findViewById(R.id.edt_re_pass);
        v.findViewById(R.id.tv_register).setOnClickListener(this);
        v.findViewById(R.id.iv_back).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        v.startAnimation(AnimationUtils.loadAnimation(
                mContext,
                androidx.appcompat.R.anim.abc_fade_in
        ));

        int id = v.getId();
        if (id == R.id.iv_back) {
            gotoLoginScreen();
        } else if (id == R.id.tv_register) {
            String mail = edtEmail.getText().toString().trim();
            String pass = edtPass.getText().toString().trim();
            String repass = edtRepass.getText().toString().trim();
            register(mail, pass, repass);
        }
    }

    private void gotoLoginScreen() {
        ((MainActivity) mContext).gotoLoginScreen();
    }

    private void register(String mail, String pass, String repass) {
        if (mail.isEmpty() || pass.isEmpty() || repass.isEmpty()) {
            Toast.makeText(mContext, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!pass.equals(repass)) {
            Toast.makeText(mContext, "Mật khẩu nhập lại không khớp", Toast.LENGTH_SHORT).show();
            return;
        }

        UserDto body = new UserDto(mail, pass, null);

        authApi.register(body).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(mContext, "Đăng ký thất bại", Toast.LENGTH_SHORT).show();
                    return;
                }
                ApiResponse res = response.body();
                Toast.makeText(mContext, res.getMessage(), Toast.LENGTH_SHORT).show();

                if ("Đăng ký thành công".equalsIgnoreCase(res.getMessage())) {
                    gotoLoginScreen();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Toast.makeText(mContext, "Lỗi kết nối server", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
