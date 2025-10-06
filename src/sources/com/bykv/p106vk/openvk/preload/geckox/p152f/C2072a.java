package com.bykv.p106vk.openvk.preload.geckox.p152f;

import com.bykv.p106vk.openvk.preload.geckox.p152f.p153a.AbstractC2073a;
import com.bykv.p106vk.openvk.preload.geckox.p152f.p153a.C2074b;
import com.bykv.p106vk.openvk.preload.geckox.p152f.p153a.C2075c;
import com.bykv.p106vk.openvk.preload.geckox.p154g.C2078b;
import com.bykv.p106vk.openvk.preload.geckox.p154g.C2079c;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2102j;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ChannelVerLoader.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.f.a */
/* loaded from: classes.dex */
public final class C2072a {

    /* renamed from: a */
    public String f6681a;

    /* renamed from: b */
    public String f6682b;

    /* renamed from: c */
    public volatile File f6683c;

    /* renamed from: d */
    volatile Long f6684d;

    /* renamed from: e */
    public AtomicBoolean f6685e = new AtomicBoolean(false);

    /* renamed from: f */
    private volatile AbstractC2073a f6686f;

    C2072a(String str, String str2) {
        this.f6681a = str;
        this.f6682b = str2;
    }

    /* renamed from: a */
    public final synchronized AbstractC2073a m11003a(String str) throws Exception {
        if (this.f6686f != null) {
            return this.f6686f;
        }
        File m11002c = m11002c(str);
        if (m11002c == null) {
            throw new FileNotFoundException("channel no exist，channel:".concat(String.valueOf(str)));
        }
        File file = new File(m11002c, "res.macv");
        File file2 = new File(m11002c, "res");
        if (file2.exists() && file2.isDirectory()) {
            this.f6686f = new C2075c(m11002c);
        } else if (file.exists() && file.isFile()) {
            this.f6686f = new C2074b(m11002c);
        } else {
            throw new RuntimeException("can not find res, dir:" + m11002c.getAbsolutePath());
        }
        return this.f6686f;
    }

    /* renamed from: a */
    public static String m11001a(String str, String str2) {
        return str2.substring(str.length() + 1);
    }

    /* renamed from: c */
    private synchronized File m11002c(String str) throws Exception {
        if (this.f6683c != null) {
            return this.f6683c;
        }
        if (this.f6684d != null && this.f6684d.longValue() == -1) {
            return null;
        }
        C2078b m11013a = C2078b.m11013a(this.f6681a + File.separator + str + File.separator + "select.lock");
        try {
            if (this.f6684d == null) {
                this.f6684d = C2102j.m11069a(new File(this.f6681a, str));
            }
            if (this.f6684d == null) {
                this.f6684d = -1L;
                return null;
            }
            File file = new File(this.f6681a, File.separator + str + File.separator + this.f6684d + File.separator + "using.lock");
            this.f6683c = file.getParentFile();
            C2079c.m11015a(file.getAbsolutePath());
            return this.f6683c;
        } finally {
            m11013a.m11014a();
        }
    }

    /* renamed from: b */
    public final int m11004b(String str) {
        try {
            File file = new File(m11002c(str), "res");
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
