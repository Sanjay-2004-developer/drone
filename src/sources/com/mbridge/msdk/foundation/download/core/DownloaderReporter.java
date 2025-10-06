package com.mbridge.msdk.foundation.download.core;

import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class DownloaderReporter {
    private static final String KEY = "key=";
    private static final String TAG = "DownloaderReporter";
    private final Map<String, String> _params;
    private final String _reportKey;

    private DownloaderReporter(Builder builder) {
        this._reportKey = builder._reportKey;
        this._params = builder._params;
    }

    public final void report() {
        String str = KEY + this._reportKey + asUrlParams(this._params);
        if (C7695k.m26035a().m26047c()) {
            C7695k.m26035a().m26045a(str);
            return;
        }
        try {
            new C7687a(C7535b.m25216d().m25238g()).post(0, C7658d.m25828a().f20754a, C7701q.m26126a(str, C7535b.m25216d().m25238g(), ""), null);
        } catch (Exception e2) {
            C7712aa.m26198d(TAG, "report exception: " + e2.getMessage());
        }
    }

    private String asUrlParams(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            StringBuilder sb = new StringBuilder();
            try {
                for (String str : map.keySet()) {
                    String encodeValue = encodeValue(map.get(str));
                    sb.append(C7198a.i.f17665c);
                    sb.append(str);
                    sb.append(C7198a.i.f17663b);
                    sb.append(encodeValue);
                }
                return sb.toString();
            } catch (Exception unused) {
            }
        }
        return "";
    }

    private String encodeValue(String str) {
        try {
            return URLEncoder.encode(str, C7199b.f17716L);
        } catch (Exception unused) {
            return str;
        }
    }

    public static class Builder {
        private final Map<String, String> _params;
        private final String _reportKey;

        public Builder(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("reportKey can not be empty");
            }
            this._reportKey = str;
            this._params = new HashMap();
        }

        public Builder add(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                try {
                    this._params.put(str, str2);
                } catch (Exception unused) {
                }
            }
            return this;
        }

        public DownloaderReporter build() {
            return new DownloaderReporter(this);
        }
    }
}
