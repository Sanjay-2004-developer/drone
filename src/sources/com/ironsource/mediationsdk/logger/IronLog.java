package com.ironsource.mediationsdk.logger;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronSourceLogger;

/* loaded from: classes3.dex */
public enum IronLog {
    API(IronSourceLogger.IronSourceTag.API),
    CALLBACK(IronSourceLogger.IronSourceTag.CALLBACK),
    ADAPTER_API(IronSourceLogger.IronSourceTag.ADAPTER_API),
    ADAPTER_CALLBACK(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK),
    NETWORK(IronSourceLogger.IronSourceTag.NETWORK),
    INTERNAL(IronSourceLogger.IronSourceTag.INTERNAL),
    NATIVE(IronSourceLogger.IronSourceTag.NATIVE),
    EVENT(IronSourceLogger.IronSourceTag.EVENT);


    /* renamed from: a */
    IronSourceLogger.IronSourceTag f16093a;

    IronLog(IronSourceLogger.IronSourceTag ironSourceTag) {
        this.f16093a = ironSourceTag;
    }

    /* renamed from: a */
    private String m21862a() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        return String.format("%s %s", m21864a(stackTrace, 5), m21865b(stackTrace, 5));
    }

    /* renamed from: a */
    private String m21863a(String str) {
        return TextUtils.isEmpty(str) ? m21862a() : String.format("%s - %s", m21862a(), str);
    }

    /* renamed from: a */
    private String m21864a(StackTraceElement[] stackTraceElementArr, int i2) {
        if (stackTraceElementArr.length <= i2) {
            return "";
        }
        String str = stackTraceElementArr[i2].getClassName().split("\\.")[r2.length - 1];
        return str.contains("$") ? str.split("\\$")[0] : str;
    }

    /* renamed from: b */
    private String m21865b(StackTraceElement[] stackTraceElementArr, int i2) {
        StackTraceElement stackTraceElement;
        int i3;
        if (stackTraceElementArr.length <= i2) {
            return "";
        }
        String[] split = stackTraceElementArr[i2].getClassName().split("\\.");
        String str = split[split.length - 1];
        if (str.contains("$")) {
            return str.split("\\$")[1] + "." + stackTraceElementArr[i2].getMethodName();
        }
        if (!stackTraceElementArr[i2].getMethodName().contains("$") || stackTraceElementArr.length <= (i3 = i2 + 1)) {
            stackTraceElement = stackTraceElementArr[i2];
        } else {
            String[] split2 = stackTraceElementArr[i3].getClassName().split("\\$");
            if (split2.length > 1) {
                return split2[1] + "." + stackTraceElementArr[i3].getMethodName();
            }
            stackTraceElement = stackTraceElementArr[i3];
        }
        return stackTraceElement.getMethodName();
    }

    public void error() {
        IronSourceLoggerManager.getLogger().log(this.f16093a, m21863a(""), 3);
    }

    public void error(String str) {
        IronSourceLoggerManager.getLogger().log(this.f16093a, m21863a(str), 3);
    }

    public void info() {
        IronSourceLoggerManager.getLogger().log(this.f16093a, m21863a(""), 1);
    }

    public void info(String str) {
        IronSourceLoggerManager.getLogger().log(this.f16093a, m21863a(str), 1);
    }

    public void verbose() {
        IronSourceLoggerManager.getLogger().log(this.f16093a, m21863a(""), 0);
    }

    public void verbose(String str) {
        IronSourceLoggerManager.getLogger().log(this.f16093a, m21863a(str), 0);
    }

    public void warning() {
        IronSourceLoggerManager.getLogger().log(this.f16093a, m21863a(""), 2);
    }

    public void warning(String str) {
        IronSourceLoggerManager.getLogger().log(this.f16093a, m21863a(str), 2);
    }
}
