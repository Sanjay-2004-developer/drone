package com.ironsource.mediationsdk.logger;

/* loaded from: classes3.dex */
public abstract class IronSourceLogger {

    /* renamed from: a */
    int f16096a;

    /* renamed from: b */
    private String f16097b;

    public class IronSourceLogLevel {
        public static final int ERROR = 3;
        public static final int INFO = 1;
        public static final int VERBOSE = 0;
        public static final int WARNING = 2;

        public IronSourceLogLevel() {
        }
    }

    public enum IronSourceTag {
        API,
        ADAPTER_API,
        CALLBACK,
        ADAPTER_CALLBACK,
        NETWORK,
        INTERNAL,
        NATIVE,
        EVENT
    }

    IronSourceLogger(String str) {
        this.f16097b = str;
        this.f16096a = 0;
    }

    IronSourceLogger(String str, int i2) {
        this.f16097b = str;
        this.f16096a = i2;
    }

    /* renamed from: a */
    int m21866a() {
        return this.f16096a;
    }

    /* renamed from: b */
    String m21867b() {
        return this.f16097b;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof IronSourceLogger)) {
            return false;
        }
        IronSourceLogger ironSourceLogger = (IronSourceLogger) obj;
        String str = this.f16097b;
        return str != null && str.equals(ironSourceLogger.f16097b);
    }

    public abstract void log(IronSourceTag ironSourceTag, String str, int i2);

    public abstract void logException(IronSourceTag ironSourceTag, String str, Throwable th);

    public void setDebugLevel(int i2) {
        this.f16096a = i2;
    }
}
