package com.bykv.p106vk.openvk.component.video.p107a.p111b.p113b;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.p211g.ThreadFactoryC2514i;
import com.ironsource.sdk.constants.C7198a;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* compiled from: VideoProxyDB.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.b.b.c */
/* loaded from: classes.dex */
public class C1888c {

    /* renamed from: b */
    private static volatile C1888c f5916b;

    /* renamed from: a */
    private final SparseArray<Map<String, C1886a>> f5917a;

    /* renamed from: c */
    private final C1889d f5918c;

    /* renamed from: d */
    private final Executor f5919d;

    /* renamed from: e */
    private volatile SQLiteStatement f5920e;

    private C1888c(Context context) {
        SparseArray<Map<String, C1886a>> sparseArray = new SparseArray<>(2);
        this.f5917a = sparseArray;
        this.f5919d = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC2514i(5, "video_proxy_db"));
        this.f5918c = new C1889d(context.getApplicationContext());
        sparseArray.put(0, new ConcurrentHashMap());
        sparseArray.put(1, new ConcurrentHashMap());
    }

    /* renamed from: a */
    public static C1888c m10224a(Context context) {
        if (f5916b == null) {
            synchronized (C1888c.class) {
                if (f5916b == null) {
                    f5916b = new C1888c(context);
                }
            }
        }
        return f5916b;
    }

    /* renamed from: a */
    public C1886a m10227a(String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map<String, C1886a> map = this.f5917a.get(i2);
        C1886a c1886a = map == null ? null : map.get(str);
        if (c1886a != null) {
            return c1886a;
        }
        try {
            Cursor query = this.f5918c.getReadableDatabase().query("video_http_header_t", null, "key=? AND flag=?", new String[]{str, String.valueOf(i2)}, null, null, null, "1");
            if (query != null) {
                if (query.getCount() > 0 && query.moveToNext()) {
                    c1886a = new C1886a(query.getString(query.getColumnIndex(C7198a.h.f17580W)), query.getString(query.getColumnIndex(IMediaFormat.KEY_MIME)), query.getInt(query.getColumnIndex("contentLength")), i2, query.getString(query.getColumnIndex("extra")));
                }
                query.close();
            }
            if (c1886a != null && map != null) {
                map.put(str, c1886a);
            }
            return c1886a;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m10229a(final C1886a c1886a) {
        if (c1886a != null) {
            Map<String, C1886a> map = this.f5917a.get(c1886a.f5914d);
            if (map != null) {
                map.put(c1886a.f5911a, c1886a);
            }
            this.f5919d.execute(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.b.b.c.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (C1888c.this.f5920e != null) {
                            C1888c.this.f5920e.clearBindings();
                        } else {
                            C1888c c1888c = C1888c.this;
                            c1888c.f5920e = c1888c.f5918c.getWritableDatabase().compileStatement("INSERT INTO video_http_header_t (key,mime,contentLength,flag,extra) VALUES(?,?,?,?,?)");
                        }
                        C1888c.this.f5920e.bindString(1, c1886a.f5911a);
                        C1888c.this.f5920e.bindString(2, c1886a.f5912b);
                        C1888c.this.f5920e.bindLong(3, c1886a.f5913c);
                        C1888c.this.f5920e.bindLong(4, c1886a.f5914d);
                        C1888c.this.f5920e.bindString(5, c1886a.f5915e);
                        C1888c.this.f5920e.executeInsert();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m10230a(Collection<String> collection, int i2) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        int size = collection.size() + 1;
        String[] strArr = new String[size];
        Map<String, C1886a> map = this.f5917a.get(i2);
        int i3 = -1;
        for (String str : collection) {
            if (map != null) {
                map.remove(str);
            }
            i3++;
            strArr[i3] = str;
        }
        strArr[i3 + 1] = String.valueOf(i2);
        try {
            this.f5918c.getWritableDatabase().delete("video_http_header_t", "key IN(" + m10226b(size) + ") AND flag=?", strArr);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private String m10226b(int i2) {
        if (i2 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i2 << 1);
        sb.append("?");
        for (int i3 = 1; i3 < i2; i3++) {
            sb.append(",?");
        }
        return sb.toString();
    }

    /* renamed from: a */
    public void m10228a(final int i2) {
        Map<String, C1886a> map = this.f5917a.get(i2);
        if (map != null) {
            map.clear();
        }
        this.f5919d.execute(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.b.b.c.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C1888c.this.f5918c.getWritableDatabase().delete("video_http_header_t", "flag=?", new String[]{String.valueOf(i2)});
                } catch (Throwable unused) {
                }
            }
        });
    }
}
