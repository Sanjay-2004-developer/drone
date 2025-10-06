package com.bykv.vk.openvk.preload.geckox.f;

import com.bykv.vk.openvk.preload.geckox.f.a.c;
import com.bykv.vk.openvk.preload.geckox.utils.j;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ChannelVerLoader.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public String f2176a;

    /* renamed from: b, reason: collision with root package name */
    public String f2177b;

    /* renamed from: c, reason: collision with root package name */
    public volatile File f2178c;

    /* renamed from: d, reason: collision with root package name */
    volatile Long f2179d;

    /* renamed from: e, reason: collision with root package name */
    public AtomicBoolean f2180e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    private volatile com.bykv.vk.openvk.preload.geckox.f.a.a f2181f;

    a(String str, String str2) {
        this.f2176a = str;
        this.f2177b = str2;
    }

    public final synchronized com.bykv.vk.openvk.preload.geckox.f.a.a a(String str) throws Exception {
        if (this.f2181f != null) {
            return this.f2181f;
        }
        File c2 = c(str);
        if (c2 == null) {
            throw new FileNotFoundException("channel no exist，channel:".concat(String.valueOf(str)));
        }
        File file = new File(c2, "res.macv");
        File file2 = new File(c2, "res");
        if (file2.exists() && file2.isDirectory()) {
            this.f2181f = new c(c2);
        } else if (file.exists() && file.isFile()) {
            this.f2181f = new com.bykv.vk.openvk.preload.geckox.f.a.b(c2);
        } else {
            throw new RuntimeException("can not find res, dir:" + c2.getAbsolutePath());
        }
        return this.f2181f;
    }

    public static String a(String str, String str2) {
        return str2.substring(str.length() + 1);
    }

    private synchronized File c(String str) throws Exception {
        if (this.f2178c != null) {
            return this.f2178c;
        }
        if (this.f2179d != null && this.f2179d.longValue() == -1) {
            return null;
        }
        com.bykv.vk.openvk.preload.geckox.g.b a2 = com.bykv.vk.openvk.preload.geckox.g.b.a(this.f2176a + File.separator + str + File.separator + "select.lock");
        try {
            if (this.f2179d == null) {
                this.f2179d = j.a(new File(this.f2176a, str));
            }
            if (this.f2179d == null) {
                this.f2179d = -1L;
                return null;
            }
            File file = new File(this.f2176a, File.separator + str + File.separator + this.f2179d + File.separator + "using.lock");
            this.f2178c = file.getParentFile();
            com.bykv.vk.openvk.preload.geckox.g.c.a(file.getAbsolutePath());
            return this.f2178c;
        } finally {
            a2.a();
        }
    }

    public final int b(String str) {
        try {
            File file = new File(c(str), "res");
            if (!file.exists() || !file.isDirectory()) {
                return 0;
            }
            int length = file.listFiles().length;
            if (length > 0) {
                return length - 1;
            }
            return 0;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }
}
