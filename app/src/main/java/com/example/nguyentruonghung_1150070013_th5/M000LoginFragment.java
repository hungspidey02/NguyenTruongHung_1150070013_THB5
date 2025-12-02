package com.example.nguyentruonghung_1150070013_th5;

import android.content.Context;
import android.content.SharedPreferences;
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

public class M000LoginFragment extends Fragment implements View.OnClickListener {

    private EditText edtEmail, edtPass;
    private Context mContext;
    private AuthApi authApi;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.m000_frg_login, container, false);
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
        v.findViewById(R.id.tv_login).setOnClickListener(this);
        v.findViewById(R.id.tv_register).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        v.startAnimation(AnimationUtils.loadAnimation(
                mContext,
                androidx.appcompat.R.anim.abc_fade_in
        ));

        int id = v.getId();
        if (id == R.id.tv_login) {
            String mail = edtEmail.getText().toString().trim();
            String pass = edtPass.getText().toString().trim();
            login(mail, pass);
        } else if (id == R.id.tv_register) {
            gotoRegisterScreen();
        }
    }

    private void gotoRegisterScreen() {
        ((MainActivity) mContext).gotoRegisterScreen();
    }

    private void login(String mail, String pass) {
        if (mail.isEmpty() || pass.isEmpty()) {
            Toast.makeText(mContext, "Vui lòng nhập email và mật khẩu", Toast.LENGTH_SHORT).show();
            return;
        }

        UserDto body = new UserDto(mail, pass, null);

        authApi.login(body).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(mContext, "Đăng nhập thất bại", Toast.LENGTH_SHORT).show();
                    return;
                }
                ApiResponse res = response.body();

                if (res.getUser() != null) {
                    // Lưu thông tin đơn giản vào SharedPreferences nếu muốn
                    SharedPreferences pref = mContext.getSharedPreferences(
                            MainActivity.SAVE_PREF, Context.MODE_PRIVATE);
                    pref.edit()
                            .putString("email", res.getUser().getEmail())
                            .putString("fullName", res.getUser().getFullName())
                            .apply();

                    Toast.makeText(mContext, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
                    // chỗ này sau có thể chuyển sang màn hình chính
                } else {
                    Toast.makeText(mContext, res.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Toast.makeText(mContext, "Lỗi kết nối server", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
