package com.ironsource.mediationsdk.utils;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Random;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class f {

    /* renamed from: d, reason: collision with root package name */
    public static final int f10612d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static final int f10613e = 2;

    /* renamed from: f, reason: collision with root package name */
    public static final String f10614f = "C38FB23A402222A0C17D34A92F971D1F";

    /* renamed from: g, reason: collision with root package name */
    public static final String f10615g = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDaUZaiASqhU4+s3JiQaIzVYtC+rZiPX2K+ZRg4C21kBZDNQM5+SEkp5GT5a9W/IR2oz6Q/ucifXcc7QEo5Xl5GX1BAhFI+8KaxPmn5Km5zFdH0aCvrrpDYQpH239Q+2uuUC79G5MpfSIw0zixU4VkF0WbVdHDpgQDds39cPl6cTwIDAQAB";

    /* renamed from: h, reason: collision with root package name */
    public static final String f10616h = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!#$%&'()*+,-./:;<=>?@[\\]^_`{|}~";

    /* renamed from: i, reason: collision with root package name */
    public static final int f10617i = 32;

    /* renamed from: j, reason: collision with root package name */
    private static final f f10618j = new f();

    /* renamed from: a, reason: collision with root package name */
    private String f10619a = "";

    /* renamed from: b, reason: collision with root package name */
    private String f10620b = "";

    /* renamed from: c, reason: collision with root package name */
    private String f10621c = "";

    private String a(String str, int i2) {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(str.charAt(random.nextInt(str.length())));
        }
        return sb.toString();
    }

    public static f b() {
        return f10618j;
    }

    public String a() throws JSONException {
        if (TextUtils.isEmpty(this.f10621c)) {
            try {
                this.f10621c = i.a(d(), f10615g);
            } catch (Exception e2) {
                String str = "Session key encryption exception: " + e2.getLocalizedMessage();
                IronLog.INTERNAL.error(str);
                throw new JSONException(str);
            }
        }
        return this.f10621c;
    }

    public String c() {
        if (TextUtils.isEmpty(this.f10619a)) {
            this.f10619a = f10614f;
        }
        return this.f10619a;
    }

    public synchronized String d() {
        if (TextUtils.isEmpty(this.f10620b)) {
            this.f10620b = a(f10616h, 32);
        }
        return this.f10620b;
    }
}
