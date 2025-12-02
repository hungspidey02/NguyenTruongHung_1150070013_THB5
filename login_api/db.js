const sql = require("mssql");

const dbConfig = {
    user: "sa",               
    password: "123",        
    server: "HUNG",            
    database: "LoginDb",
    options: {
        encrypt: false,
        trustServerCertificate: true
    }
};

async function getConnection() {
    try {
        const pool = await sql.connect(dbConfig);
        console.log("KẾT NỐI SQL SERVER THÀNH CÔNG");
        return pool;
    } catch (err) {
        console.error("LỖI KẾT NỐI SQL SERVER:", err);
        throw err;
    }
}

module.exports = {
    sql,
    getConnection
};
