package com.apm.insight.p020l;

import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* renamed from: com.apm.insight.l.e */
/* loaded from: classes.dex */
public class C0816e extends PrintWriter {

    /* renamed from: a */
    private MessageDigest f1330a;

    /* renamed from: b */
    private Charset f1331b;

    /* renamed from: c */
    private a f1332c;

    /* renamed from: com.apm.insight.l.e$a */
    public static class a {
        /* renamed from: a */
        public boolean mo1418a(String str) {
            return true;
        }
    }

    public C0816e(OutputStream outputStream, MessageDigest messageDigest, a aVar) {
        super(outputStream);
        this.f1331b = null;
        this.f1330a = messageDigest;
        this.f1332c = aVar;
        if (messageDigest != null) {
            this.f1331b = Charset.defaultCharset();
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(int i2) {
        super.write(i2);
        MessageDigest messageDigest = this.f1330a;
        if (messageDigest != null) {
            messageDigest.update((byte) i2);
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(String str, int i2, int i3) {
        super.write(str, i2, i3);
        if (this.f1330a != null) {
            a aVar = this.f1332c;
            if (aVar == null || aVar.mo1418a(str)) {
                this.f1330a.update(this.f1331b.encode(CharBuffer.wrap(str, i2, i3 + i2)).array());
            }
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(char[] cArr, int i2, int i3) {
        super.write(cArr, i2, i3);
        MessageDigest messageDigest = this.f1330a;
        if (messageDigest != null) {
            messageDigest.update(this.f1331b.encode(CharBuffer.wrap(cArr)).array());
        }
    }
}
