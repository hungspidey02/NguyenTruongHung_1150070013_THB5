
const express = require("express");
const cors = require("cors");
const { sql, getConnection } = require("./db");

const app = express();
const PORT = 3000;

app.use(cors());
app.use(express.json());


app.get("/", (req, res) => {
    res.json({ message: "Login API is running" });
});

app.post("/api/register", async (req, res) => {
    const { email, password, fullName } = req.body;

    if (!email || !password) {
        return res.status(400).json({ message: "Email và mật khẩu không được rỗng" });
    }

    try {
        const pool = await getConnection();


        const check = await pool.request()
            .input("Email", sql.NVarChar, email)
            .query("SELECT Id FROM Users WHERE Email = @Email");

        if (check.recordset.length > 0) {
            return res.status(400).json({ message: "Email đã tồn tại" });
        }

 
        await pool.request()
            .input("Email", sql.NVarChar, email)
            .input("Password", sql.NVarChar, password)
            .input("FullName", sql.NVarChar, fullName || null)
            .query(`
                INSERT INTO Users (Email, Password, FullName)
                VALUES (@Email, @Password, @FullName)
            `);

        return res.json({ message: "Đăng ký thành công" });
    } catch (err) {
        console.error("Register error:", err);
        return res.status(500).json({ message: "Lỗi server" });
    }
});


app.post("/api/login", async (req, res) => {
    const { email, password } = req.body;

    if (!email || !password) {
        return res.status(400).json({ message: "Email và mật khẩu không được rỗng" });
    }

    try {
        const pool = await getConnection();

        const result = await pool.request()
            .input("Email", sql.NVarChar, email)
            .input("Password", sql.NVarChar, password)
            .query(`
                SELECT Id, Email, FullName, CreatedAt
                FROM Users
                WHERE Email = @Email AND Password = @Password
            `);

        if (result.recordset.length === 0) {
            return res.status(401).json({ message: "Email hoặc mật khẩu không đúng" });
        }

        const user = result.recordset[0];

        return res.json({
            message: "Đăng nhập thành công",
            user
        });
    } catch (err) {
        console.error("Login error:", err);
        return res.status(500).json({ message: "Lỗi server" });
    }
});

app.listen(PORT, () => {
    console.log(`Server listening at http://localhost:${PORT}`);
});
