package com.example.fullform;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class AcronymDBHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "acronyms.db";
    private static final int DATABASE_VERSION = 2;

    public AcronymDBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE acronyms (id INTEGER PRIMARY KEY, acronym TEXT, fullform TEXT)");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('RAM', 'Random Access Memory')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('CPU', 'Central Processing Unit')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('IMAP', 'Internet Message Access Protocol')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('JSP', 'Java Server Pages')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('JSON', 'JavaScript Object Notation')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('HDD', 'Hard Disk Drive')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('BIOS', 'Basic Input Output System')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('DNS', 'Domain Name System')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('API', 'Application Programming Interface')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('RAID', 'Redundant Array of Independent Disks')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('XML', 'Extensible Markup Language')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('VPN', 'Virtual Private Network')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('OCR', 'Optical Character Recognition')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('XSS','Cross-Site Scripting')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('ASCII','American Standard Code for Information Interchange')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('OMR', 'Optical Mark Reader')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('DHCP', 'Dynamic Host Configuration Protocol')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('SFTP', 'SSH File Transfer Protocol')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('REST', 'Representational State Transfer')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('JWT', 'JSON Web Token')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('SRAM', 'Static RAM')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('TCP', 'Transmission Control Protocol')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('UDP', 'User Datagram Protocol')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('URL', 'Uniform Resource Locator')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('WAN', 'Wide Area Network')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('NAT', 'Network Address Translation')");
        db.execSQL("INSERT INTO acronyms (acronym, fullform) VALUES ('WORA', 'Write Once Run Anywhere')");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS acronyms");
        onCreate(db);
    }
}
