package com.apm.insight;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.apm.insight.a */
/* loaded from: classes.dex */
public class C0745a {

    /* renamed from: a */
    private Map<CrashType, List<AttachUserData>> f951a = new HashMap();

    /* renamed from: b */
    private Map<CrashType, List<AttachUserData>> f952b = new HashMap();

    /* renamed from: c */
    private Map<String, String> f953c = new HashMap();

    /* renamed from: d */
    private ICrashFilter f954d = null;

    /* renamed from: c */
    private void m1138c(CrashType crashType, AttachUserData attachUserData) {
        List<AttachUserData> list;
        if (this.f951a.get(crashType) == null) {
            list = new ArrayList<>();
            this.f951a.put(crashType, list);
        } else {
            list = this.f951a.get(crashType);
        }
        list.add(attachUserData);
    }

    /* renamed from: d */
    private void m1139d(CrashType crashType, AttachUserData attachUserData) {
        List<AttachUserData> list;
        if (this.f952b.get(crashType) == null) {
            list = new ArrayList<>();
            this.f952b.put(crashType, list);
        } else {
            list = this.f952b.get(crashType);
        }
        list.add(attachUserData);
    }

    /* renamed from: e */
    private void m1140e(CrashType crashType, AttachUserData attachUserData) {
        List<AttachUserData> list = this.f951a.get(crashType);
        if (list != null) {
            list.remove(attachUserData);
        }
    }

    /* renamed from: f */
    private void m1141f(CrashType crashType, AttachUserData attachUserData) {
        List<AttachUserData> list = this.f952b.get(crashType);
        if (list != null) {
            list.remove(attachUserData);
        }
    }

    /* renamed from: a */
    public List<AttachUserData> m1142a(CrashType crashType) {
        return this.f951a.get(crashType);
    }

    /* renamed from: a */
    public Map<String, String> m1143a() {
        return this.f953c;
    }

    /* renamed from: a */
    void m1144a(AttachUserData attachUserData, CrashType crashType) {
        if (crashType == CrashType.ALL) {
            m1138c(CrashType.LAUNCH, attachUserData);
            m1138c(CrashType.JAVA, attachUserData);
            m1138c(CrashType.CUSTOM_JAVA, attachUserData);
            m1138c(CrashType.NATIVE, attachUserData);
            m1138c(CrashType.ANR, attachUserData);
            crashType = CrashType.DART;
        }
        m1138c(crashType, attachUserData);
    }

    /* renamed from: a */
    void m1145a(CrashType crashType, AttachUserData attachUserData) {
        if (crashType == CrashType.ALL) {
            m1140e(CrashType.LAUNCH, attachUserData);
            m1140e(CrashType.JAVA, attachUserData);
            m1140e(CrashType.CUSTOM_JAVA, attachUserData);
            m1140e(CrashType.NATIVE, attachUserData);
            m1140e(CrashType.ANR, attachUserData);
            crashType = CrashType.DART;
        }
        m1140e(crashType, attachUserData);
    }

    /* renamed from: a */
    void m1146a(ICrashFilter iCrashFilter) {
        this.f954d = iCrashFilter;
    }

    /* renamed from: a */
    void m1147a(Map<? extends String, ? extends String> map) {
        this.f953c.putAll(map);
    }

    /* renamed from: b */
    public ICrashFilter m1148b() {
        return this.f954d;
    }

    /* renamed from: b */
    public List<AttachUserData> m1149b(CrashType crashType) {
        return this.f952b.get(crashType);
    }

    /* renamed from: b */
    void m1150b(AttachUserData attachUserData, CrashType crashType) {
        if (crashType == CrashType.ALL) {
            m1139d(CrashType.LAUNCH, attachUserData);
            m1139d(CrashType.JAVA, attachUserData);
            m1139d(CrashType.CUSTOM_JAVA, attachUserData);
            m1139d(CrashType.NATIVE, attachUserData);
            m1139d(CrashType.ANR, attachUserData);
            crashType = CrashType.DART;
        }
        m1139d(crashType, attachUserData);
    }

    /* renamed from: b */
    void m1151b(CrashType crashType, AttachUserData attachUserData) {
        if (crashType == CrashType.ALL) {
            m1141f(CrashType.LAUNCH, attachUserData);
            m1141f(CrashType.JAVA, attachUserData);
            m1141f(CrashType.CUSTOM_JAVA, attachUserData);
            m1141f(CrashType.NATIVE, attachUserData);
            m1141f(CrashType.ANR, attachUserData);
            crashType = CrashType.DART;
        }
        m1141f(crashType, attachUserData);
    }
}
