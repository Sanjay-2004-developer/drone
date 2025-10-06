package com.mbridge.msdk.foundation.p332a.p333a;

import android.content.Context;
import android.content.SharedPreferences;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.FastKV;

/* compiled from: SharedPerferenceManager.java */
/* renamed from: com.mbridge.msdk.foundation.a.a.a */
/* loaded from: classes3.dex */
public class C7525a {

    /* renamed from: a */
    public static final String f20085a = "a";

    /* renamed from: e */
    private static C7525a f20086e;

    /* renamed from: b */
    SharedPreferences f20087b;

    /* renamed from: c */
    FastKV f20088c;

    /* renamed from: d */
    private final boolean f20089d;

    private C7525a() {
        C7536c.m25244a();
        this.f20089d = true;
    }

    /* renamed from: a */
    public static synchronized C7525a m25066a() {
        C7525a c7525a;
        synchronized (C7525a.class) {
            if (f20086e == null) {
                f20086e = new C7525a();
            }
            c7525a = f20086e;
        }
        return c7525a;
    }

    /* renamed from: a */
    public final void m25070a(String str, String str2) {
        try {
            Context m25238g = C7535b.m25216d().m25238g();
            if (m25238g == null) {
                return;
            }
            if (this.f20089d && this.f20088c == null) {
                try {
                    this.f20088c = new FastKV.Builder(C7614e.m25687b(EnumC7612c.MBRIDGE_700_CONFIG), "mbridge").build();
                } catch (Exception unused) {
                    this.f20088c = null;
                }
            }
            FastKV fastKV = this.f20088c;
            if (fastKV != null) {
                try {
                    fastKV.putString(str, str2);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            }
            if (this.f20087b == null && m25238g != null) {
                this.f20087b = m25238g.getSharedPreferences("mbridge", 0);
            }
            SharedPreferences.Editor edit = this.f20087b.edit();
            edit.putString(str, str2);
            edit.apply();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m25068a(String str, int i2) {
        try {
            Context m25238g = C7535b.m25216d().m25238g();
            if (m25238g == null) {
                return;
            }
            if (this.f20089d && this.f20088c == null) {
                try {
                    this.f20088c = new FastKV.Builder(C7614e.m25687b(EnumC7612c.MBRIDGE_700_CONFIG), "mbridge").build();
                } catch (Exception unused) {
                    this.f20088c = null;
                }
            }
            FastKV fastKV = this.f20088c;
            if (fastKV != null) {
                try {
                    fastKV.putInt(str, i2);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            }
            if (this.f20087b == null && m25238g != null) {
                this.f20087b = m25238g.getSharedPreferences("mbridge", 0);
            }
            SharedPreferences.Editor edit = this.f20087b.edit();
            edit.putInt(str, i2);
            edit.apply();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m25069a(String str, long j2) {
        try {
            Context m25238g = C7535b.m25216d().m25238g();
            if (m25238g == null) {
                C7712aa.m26198d(f20085a, "context is null in put");
                return;
            }
            if (this.f20089d && this.f20088c == null) {
                try {
                    this.f20088c = new FastKV.Builder(C7614e.m25687b(EnumC7612c.MBRIDGE_700_CONFIG), "mbridge").build();
                } catch (Exception unused) {
                    this.f20088c = null;
                }
            }
            FastKV fastKV = this.f20088c;
            if (fastKV != null) {
                try {
                    fastKV.putLong(str, j2);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            }
            if (this.f20087b == null && m25238g != null) {
                this.f20087b = m25238g.getSharedPreferences("mbridge", 0);
            }
            SharedPreferences.Editor edit = this.f20087b.edit();
            edit.putLong(str, j2);
            edit.apply();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public final Long m25067a(String str) {
        try {
            Context m25238g = C7535b.m25216d().m25238g();
            if (m25238g == null) {
                C7712aa.m26198d(f20085a, "context is null in get");
                return 0L;
            }
            if (this.f20089d && this.f20088c == null) {
                try {
                    this.f20088c = new FastKV.Builder(C7614e.m25687b(EnumC7612c.MBRIDGE_700_CONFIG), "mbridge").build();
                } catch (Exception unused) {
                    this.f20088c = null;
                }
            }
            FastKV fastKV = this.f20088c;
            if (fastKV != null) {
                try {
                    return Long.valueOf(fastKV.getLong(str, 0L));
                } catch (Exception unused2) {
                    return 0L;
                }
            }
            if (this.f20087b == null && m25238g != null) {
                this.f20087b = m25238g.getSharedPreferences("mbridge", 0);
            }
            return Long.valueOf(this.f20087b.getLong(str, 0L));
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: b */
    public final int m25071b(String str, int i2) {
        try {
            Context m25238g = C7535b.m25216d().m25238g();
            if (m25238g == null) {
                return i2;
            }
            if (this.f20089d && this.f20088c == null) {
                try {
                    this.f20088c = new FastKV.Builder(C7614e.m25687b(EnumC7612c.MBRIDGE_700_CONFIG), "mbridge").build();
                } catch (Exception unused) {
                    this.f20088c = null;
                }
            }
            FastKV fastKV = this.f20088c;
            if (fastKV != null) {
                try {
                    return fastKV.getInt(str, i2);
                } catch (Exception unused2) {
                    return i2;
                }
            }
            if (this.f20087b == null) {
                this.f20087b = m25238g.getSharedPreferences("mbridge", 0);
            }
            return this.f20087b.getInt(str, i2);
        } catch (Exception e2) {
            e2.printStackTrace();
            return i2;
        }
    }

    /* renamed from: b */
    public final String m25072b(String str) {
        try {
            Context m25238g = C7535b.m25216d().m25238g();
            if (m25238g == null) {
                return null;
            }
            if (this.f20089d && this.f20088c == null) {
                try {
                    this.f20088c = new FastKV.Builder(C7614e.m25687b(EnumC7612c.MBRIDGE_700_CONFIG), "mbridge").build();
                } catch (Exception unused) {
                    this.f20088c = null;
                }
            }
            FastKV fastKV = this.f20088c;
            if (fastKV != null) {
                try {
                    return fastKV.getString(str, "");
                } catch (Exception unused2) {
                    return "";
                }
            }
            if (this.f20087b == null && m25238g != null) {
                this.f20087b = m25238g.getSharedPreferences("mbridge", 0);
            }
            return this.f20087b.getString(str, "");
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public final void m25073c(String str) {
        Context m25238g = C7535b.m25216d().m25238g();
        if (m25238g == null) {
            return;
        }
        if (this.f20089d && this.f20088c == null) {
            try {
                this.f20088c = new FastKV.Builder(C7614e.m25687b(EnumC7612c.MBRIDGE_700_CONFIG), "mbridge").build();
            } catch (Exception unused) {
                this.f20088c = null;
            }
        }
        FastKV fastKV = this.f20088c;
        if (fastKV != null) {
            try {
                fastKV.remove(str);
            } catch (Exception unused2) {
            }
        } else {
            if (this.f20087b == null && m25238g != null) {
                this.f20087b = m25238g.getSharedPreferences("mbridge", 0);
            }
            this.f20087b.edit().remove(str).apply();
        }
    }
}
