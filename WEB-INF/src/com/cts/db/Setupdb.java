package com.cts.db;

import java.sql.*;

public class Setupdb {
    public boolean getA(){
        DbConnector dbConnector = new DbConnector();
        Connection con = dbConnector.getConnector();
        try {
            Statement st = con.createStatement();
            boolean x = st.execute("""
                    -- USERS TABLE
                    CREATE TABLE IF NOT EXISTS users (
                        uid INTEGER PRIMARY KEY AUTOINCREMENT,
                        name TEXT NOT NULL,
                        email TEXT UNIQUE NOT NULL UNIQUE,
                        password TEXT NOT NULL,
                        phone TEXT,
                        role TEXT NOT NULL,
                        status TEXT DEFAULT 'ACTIVE'
                    );

                    -- AGENT COMPANIES TABLE
                    CREATE TABLE IF NOT EXISTS agent_companies (
                        cid INTEGER PRIMARY KEY AUTOINCREMENT,
                        c_name TEXT NOT NULL
                    );

                    -- AGENTS TABLE
                    CREATE TABLE IF NOT EXISTS agents (
                        agnt_id INTEGER PRIMARY KEY AUTOINCREMENT,
                        uid INTEGER NOT NULL,
                        cid INTEGER NOT NULL,

                        FOREIGN KEY (uid) REFERENCES users(uid),
                        FOREIGN KEY (cid) REFERENCES agent_companies(cid)
                    );

                    -- USER STORED ADDRESS TABLE
                    CREATE TABLE IF NOT EXISTS user_stored_address (
                        aid INTEGER PRIMARY KEY AUTOINCREMENT,
                        uid INTEGER NOT NULL,
                        address TEXT NOT NULL,

                        FOREIGN KEY (uid) REFERENCES users(uid)
                    );

                    -- SHIPMENTS TABLE
                    CREATE TABLE IF NOT EXISTS shipments (
                        sid INTEGER PRIMARY KEY AUTOINCREMENT,
                        from_address_id INTEGER NOT NULL,
                        to_address TEXT NOT NULL,
                        pkg_typ TEXT NOT NULL,
                        delivery_typ TEXT NOT NULL,
                        s_status TEXT DEFAULT 'CREATED',
                        s_place TEXT,
                        uid INTEGER NOT NULL,
                        agnt_id INTEGER,
                        agnt_c_id INTEGER,
                        created_at DATETIME DEFAULT CURRENT_TIMESTAMP,

                        FOREIGN KEY (from_address_id)
                            REFERENCES user_stored_address(aid),

                        FOREIGN KEY (uid)
                            REFERENCES users(uid),

                        FOREIGN KEY (agnt_id)
                            REFERENCES agents(agnt_id),

                        FOREIGN KEY (agnt_c_id)
                            REFERENCES agent_companies(cid)
                    );

                    --Notifications
                    CREATE TABLE notifications (
                        n_id	INTEGER NOT NULL,
                        uid	INTEGER,
                        n_type	TEXT NOT NULL,
                        n_title	TEXT NOT NULL,
                        n_desc	TEXT,
                        created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                        is_read INTEGER DEFAULT 0,
                        PRIMARY KEY(n_id AUTOINCREMENT),
                        FOREIGN KEY(uid) REFERENCES users(uid)
                    );
                    
                    -- SHIPMENT HISTORY TABLE
                    CREATE TABLE IF NOT EXISTS shipment_history (
                        shid INTEGER PRIMARY KEY AUTOINCREMENT,
                        sid INTEGER NOT NULL,
                        location TEXT NOT NULL,
                        status TEXT NOT NULL,
                        agent_id INTEGER,
                        updated_at DATETIME DEFAULT CURRENT_TIMESTAMP,

                        FOREIGN KEY (sid)
                            REFERENCES shipments(sid),

                        FOREIGN KEY (agent_id)
                            REFERENCES agents(agnt_id)
                    );

                    -- REPORT VIEW
                    
                    CREATE VIEW IF NOT EXISTS report AS
                    SELECT
                        s.sid,
                        u.uid,
                        usa.address AS from_address,
                        s.to_address,
                        s.pkg_typ,
                        s.delivery_typ,
                        s.s_status,
                        s.s_place,
                        u.name AS uname,
                        auser.name AS agnt_name,
                        ac.c_name AS agnt_company_name
                    FROM shipments s
                    JOIN users u
                        ON s.uid = u.uid
                    LEFT JOIN user_stored_address usa
                        ON s.from_address_id = usa.aid
                    LEFT JOIN agents ag
                        ON s.agnt_id = ag.agnt_id
                    LEFT JOIN users auser
                        ON ag.uid = auser.uid
                    LEFT JOIN agent_companies ac
                        ON s.agnt_c_id = ac.cid;
                                        """);
            if (x) {
                System.out.println("Db Tables setup completed!");
            }else{
                System.err.println("Failed to Create Tables");
            }
            return x;
        } catch (SQLException e) {
            e.printStackTrace(System.err);
        }
        return false;
    }
}
