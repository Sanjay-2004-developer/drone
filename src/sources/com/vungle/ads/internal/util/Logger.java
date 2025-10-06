package com.vungle.ads.internal.util;

import android.util.Log;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.sdk.constants.C7199b;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: Logger.kt */
@Metadata(m29323d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, m29324d2 = {"Lcom/vungle/ads/internal/util/Logger;", "", "()V", "Companion", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
/* loaded from: classes4.dex */
public final class Logger {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static boolean enabled;

    @JvmStatic
    /* renamed from: d */
    public static final int m29231d(String str, String str2) {
        return INSTANCE.m29236d(str, str2);
    }

    @JvmStatic
    /* renamed from: e */
    public static final int m29232e(String str, String str2) {
        return INSTANCE.m29237e(str, str2);
    }

    @JvmStatic
    /* renamed from: e */
    public static final int m29233e(String str, String str2, Throwable th) {
        return INSTANCE.m29238e(str, str2, th);
    }

    @JvmStatic
    /* renamed from: w */
    public static final int m29234w(String str, String str2) {
        return INSTANCE.m29239w(str, str2);
    }

    @JvmStatic
    /* renamed from: w */
    public static final int m29235w(String str, String str2, Throwable th) {
        return INSTANCE.m29240w(str, str2, th);
    }

    /* compiled from: Logger.kt */
    @Metadata(m29323d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007J\u001c\u0010\n\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007J&\u0010\n\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0004J\u001c\u0010\u000f\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007J&\u0010\u000f\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m29324d2 = {"Lcom/vungle/ads/internal/util/Logger$Companion;", "", "()V", C7199b.f17741r, "", "d", "", "tag", "", "message", "e", "throwable", "", C7069a.f16129h, "", "w", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void enable(boolean enabled) {
            Companion companion = Logger.INSTANCE;
            Logger.enabled = enabled;
        }

        @JvmStatic
        /* renamed from: d */
        public final int m29236d(String tag, String message) {
            if (!Logger.enabled || tag == null || message == null) {
                return -1;
            }
            return Log.d(tag, message);
        }

        @JvmStatic
        /* renamed from: e */
        public final int m29237e(String tag, String message) {
            if (!Logger.enabled || tag == null || message == null) {
                return -1;
            }
            return Log.e(tag, message);
        }

        @JvmStatic
        /* renamed from: e */
        public final int m29238e(String tag, String message, Throwable throwable) {
            if (!Logger.enabled || tag == null || message == null) {
                return -1;
            }
            return Log.e(tag, message, throwable);
        }

        @JvmStatic
        /* renamed from: w */
        public final int m29239w(String tag, String message) {
            if (!Logger.enabled || tag == null || message == null) {
                return -1;
            }
            return Log.w(tag, message);
        }

        @JvmStatic
        /* renamed from: w */
        public final int m29240w(String tag, String message, Throwable throwable) {
            if (!Logger.enabled || message == null || throwable == null) {
                return -1;
            }
            Log.w(tag, message, throwable);
            return -1;
        }
    }
}
