package com.ironsource.mediationsdk.utils;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Random;
import org.json.JSONException;

/* renamed from: com.ironsource.mediationsdk.utils.f */
/* loaded from: classes3.dex */
public class C7144f {

    /* renamed from: d */
    public static final int f16770d = 1;

    /* renamed from: e */
    public static final int f16771e = 2;

    /* renamed from: f */
    public static final String f16772f = "C38FB23A402222A0C17D34A92F971D1F";

    /* renamed from: g */
    public static final String f16773g = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDaUZaiASqhU4+s3JiQaIzVYtC+rZiPX2K+ZRg4C21kBZDNQM5+SEkp5GT5a9W/IR2oz6Q/ucifXcc7QEo5Xl5GX1BAhFI+8KaxPmn5Km5zFdH0aCvrrpDYQpH239Q+2uuUC79G5MpfSIw0zixU4VkF0WbVdHDpgQDds39cPl6cTwIDAQAB";

    /* renamed from: h */
    public static final String f16774h = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!#$%&'()*+,-./:;<=>?@[\\]^_`{|}~";

    /* renamed from: i */
    public static final int f16775i = 32;

    /* renamed from: j */
    private static final C7144f f16776j = new C7144f();

    /* renamed from: a */
    private String f16777a = "";

    /* renamed from: b */
    private String f16778b = "";

    /* renamed from: c */
    private String f16779c = "";

    /* renamed from: a */
    private String m22608a(String str, int i2) {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(str.charAt(random.nextInt(str.length())));
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static C7144f m22609b() {
        return f16776j;
    }

    /* renamed from: a */
    public String m22610a() throws JSONException {
        if (TextUtils.isEmpty(this.f16779c)) {
            try {
                this.f16779c = C7147i.m22637a(m22612d(), f16773g);
            } catch (Exception e2) {
                String str = "Session key encryption exception: " + e2.getLocalizedMessage();
                IronLog.INTERNAL.error(str);
                throw new JSONException(str);
            }
        }
        return this.f16779c;
    }

    /* renamed from: c */
    public String m22611c() {
        if (TextUtils.isEmpty(this.f16777a)) {
            this.f16777a = f16772f;
        }
        return this.f16777a;
    }

    /* renamed from: d */
    public synchronized String m22612d() {
        if (TextUtils.isEmpty(this.f16778b)) {
            this.f16778b = m22608a(f16774h, 32);
        }
        return this.f16778b;
    }
}
