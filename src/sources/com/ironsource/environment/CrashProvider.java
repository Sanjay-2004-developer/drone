package com.ironsource.environment;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;

/* loaded from: classes3.dex */
public class CrashProvider extends ContentProvider {

    /* renamed from: a */
    Context f14546a;

    /* renamed from: b */
    C6892f f14547b;

    /* renamed from: c */
    String f14548c;

    /* renamed from: e */
    Uri f14550e;

    /* renamed from: h */
    String f14553h;

    /* renamed from: i */
    String f14554i;

    /* renamed from: d */
    UriMatcher f14549d = new UriMatcher(-1);

    /* renamed from: f */
    final int f14551f = 1;

    /* renamed from: g */
    final int f14552g = 2;

    /* renamed from: j */
    final String f14555j = "REPORTS";

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        int match = this.f14549d.match(uri);
        if (match == 1) {
            return this.f14553h;
        }
        if (match == 2) {
            return this.f14554i;
        }
        throw new IllegalArgumentException("Invalid URI: " + uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.f14546a = getContext();
        this.f14547b = new C6892f(this.f14546a);
        this.f14548c = this.f14546a.getPackageName();
        this.f14550e = Uri.parse("content://" + this.f14548c + "/REPORTS");
        this.f14553h = "vnd.android.cursor.dir/CrashReporter.Reports";
        this.f14554i = "vnd.android.cursor.item/CrashReporter/Reports";
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int match = this.f14549d.match(uri);
        if (match == 1) {
            return C6892f.m20559c();
        }
        if (match == 2) {
            return C6892f.m20554a(Integer.parseInt(uri.getLastPathSegment()));
        }
        throw new IllegalArgumentException("Invalid URI: " + uri);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
