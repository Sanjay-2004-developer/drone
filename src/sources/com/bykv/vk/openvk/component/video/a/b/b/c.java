package com.bykv.vk.openvk.component.video.a.b.b;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.g.i;
import com.ironsource.sdk.constants.a;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* compiled from: VideoProxyDB.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    private static volatile c f1473b;

    /* renamed from: a, reason: collision with root package name */
    private final SparseArray<Map<String, a>> f1474a;

    /* renamed from: c, reason: collision with root package name */
    private final d f1475c;

    /* renamed from: d, reason: collision with root package name */
    private final Executor f1476d;

    /* renamed from: e, reason: collision with root package name */
    private volatile SQLiteStatement f1477e;

    private c(Context context) {
        SparseArray<Map<String, a>> sparseArray = new SparseArray<>(2);
        this.f1474a = sparseArray;
        this.f1476d = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new i(5, "video_proxy_db"));
        this.f1475c = new d(context.getApplicationContext());
        sparseArray.put(0, new ConcurrentHashMap());
        sparseArray.put(1, new ConcurrentHashMap());
    }

    public static c a(Context context) {
        if (f1473b == null) {
            synchronized (c.class) {
                if (f1473b == null) {
                    f1473b = new c(context);
                }
            }
        }
        return f1473b;
    }

    public a a(String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map<String, a> map = this.f1474a.get(i2);
        a aVar = map == null ? null : map.get(str);
        if (aVar != null) {
            return aVar;
        }
        try {
            Cursor query = this.f1475c.getReadableDatabase().query("video_http_header_t", null, "key=? AND flag=?", new String[]{str, String.valueOf(i2)}, null, null, null, "1");
            if (query != null) {
                if (query.getCount() > 0 && query.moveToNext()) {
                    aVar = new a(query.getString(query.getColumnIndex(a.h.W)), query.getString(query.getColumnIndex(IMediaFormat.KEY_MIME)), query.getInt(query.getColumnIndex("contentLength")), i2, query.getString(query.getColumnIndex("extra")));
                }
                query.close();
            }
            if (aVar != null && map != null) {
                map.put(str, aVar);
            }
            return aVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void a(final a aVar) {
        if (aVar != null) {
            Map<String, a> map = this.f1474a.get(aVar.f1471d);
            if (map != null) {
                map.put(aVar.f1468a, aVar);
            }
            this.f1476d.execute(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.b.b.c.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (c.this.f1477e != null) {
                            c.this.f1477e.clearBindings();
                        } else {
                            c cVar = c.this;
                            cVar.f1477e = cVar.f1475c.getWritableDatabase().compileStatement("INSERT INTO video_http_header_t (key,mime,contentLength,flag,extra) VALUES(?,?,?,?,?)");
                        }
                        c.this.f1477e.bindString(1, aVar.f1468a);
                        c.this.f1477e.bindString(2, aVar.f1469b);
                        c.this.f1477e.bindLong(3, aVar.f1470c);
                        c.this.f1477e.bindLong(4, aVar.f1471d);
                        c.this.f1477e.bindString(5, aVar.f1472e);
                        c.this.f1477e.executeInsert();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    public void a(Collection<String> collection, int i2) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        int size = collection.size() + 1;
        String[] strArr = new String[size];
        Map<String, a> map = this.f1474a.get(i2);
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
            this.f1475c.getWritableDatabase().delete("video_http_header_t", "key IN(" + b(size) + ") AND flag=?", strArr);
        } catch (Throwable unused) {
        }
    }

    private String b(int i2) {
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

    public void a(final int i2) {
        Map<String, a> map = this.f1474a.get(i2);
        if (map != null) {
            map.clear();
        }
        this.f1476d.execute(new Runnable() { // from class: com.bykv.vk.openvk.component.video.a.b.b.c.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    c.this.f1475c.getWritableDatabase().delete("video_http_header_t", "flag=?", new String[]{String.valueOf(i2)});
                } catch (Throwable unused) {
                }
            }
        });
    }
}
