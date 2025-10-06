package com.mbridge.msdk.mbsignalcommon.windvane;

/* compiled from: MimeTypeEnum.java */
/* loaded from: classes3.dex */
public enum e {
    JS("js", "application/x-javascript"),
    CSS("css", "text/css"),
    JPG("jpg", "image/jpeg"),
    JPEG("jpep", "image/jpeg"),
    PNG("png", "image/png"),
    WEBP("webp", "image/webp"),
    GIF("gif", "image/gif"),
    HTM("htm", "text/html"),
    HTML("html", "text/html");


    /* renamed from: j, reason: collision with root package name */
    private String f14949j;

    /* renamed from: k, reason: collision with root package name */
    private String f14950k;

    e(String str, String str2) {
        this.f14949j = str;
        this.f14950k = str2;
    }

    public final String a() {
        return this.f14949j;
    }

    public final String b() {
        return this.f14950k;
    }
}
