package com.example.cdauthy;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "accounts")
public class Account {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public String issuer;
    public String account;
    public long[] secret;

    public Account(String issuer, String account, long[] secret) {
        this.issuer = issuer;
        this.account = account;
        this.secret = secret;
    }
}
