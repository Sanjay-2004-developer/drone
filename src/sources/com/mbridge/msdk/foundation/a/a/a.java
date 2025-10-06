package com.mbridge.msdk.foundation.a.a;

import android.content.Context;
import android.content.SharedPreferences;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.b.e;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.aa;

/* compiled from: SharedPerferenceManager.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String f13276a = "a";

    /* renamed from: e, reason: collision with root package name */
    private static a f13277e;

    /* renamed from: b, reason: collision with root package name */
    SharedPreferences f13278b;

    /* renamed from: c, reason: collision with root package name */
    FastKV f13279c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f13280d;

    private a() {
        c.a();
        this.f13280d = true;
    }

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (f13277e == null) {
                f13277e = new a();
            }
            aVar = f13277e;
        }
        return aVar;
    }

    public final void a(String str, String str2) {
        try {
            Context g2 = b.d().g();
            if (g2 == null) {
                return;
            }
            if (this.f13280d && this.f13279c == null) {
                try {
                    this.f13279c = new FastKV.Builder(e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_CONFIG), "mbridge").build();
                } catch (Exception unused) {
                    this.f13279c = null;
                }
            }
            FastKV fastKV = this.f13279c;
            if (fastKV != null) {
                try {
                    fastKV.putString(str, str2);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            }
            if (this.f13278b == null && g2 != null) {
                this.f13278b = g2.getSharedPreferences("mbridge", 0);
            }
            SharedPreferences.Editor edit = this.f13278b.edit();
            edit.putString(str, str2);
            edit.apply();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(String str, int i2) {
        try {
            Context g2 = b.d().g();
            if (g2 == null) {
                return;
            }
            if (this.f13280d && this.f13279c == null) {
                try {
                    this.f13279c = new FastKV.Builder(e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_CONFIG), "mbridge").build();
                } catch (Exception unused) {
                    this.f13279c = null;
                }
            }
            FastKV fastKV = this.f13279c;
            if (fastKV != null) {
                try {
                    fastKV.putInt(str, i2);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            }
            if (this.f13278b == null && g2 != null) {
                this.f13278b = g2.getSharedPreferences("mbridge", 0);
            }
            SharedPreferences.Editor edit = this.f13278b.edit();
            edit.putInt(str, i2);
            edit.apply();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(String str, long j2) {
        try {
            Context g2 = b.d().g();
            if (g2 == null) {
                aa.d(f13276a, "context is null in put");
                return;
            }
            if (this.f13280d && this.f13279c == null) {
                try {
                    this.f13279c = new FastKV.Builder(e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_CONFIG), "mbridge").build();
                } catch (Exception unused) {
                    this.f13279c = null;
                }
            }
            FastKV fastKV = this.f13279c;
            if (fastKV != null) {
                try {
                    fastKV.putLong(str, j2);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            }
            if (this.f13278b == null && g2 != null) {
                this.f13278b = g2.getSharedPreferences("mbridge", 0);
            }
            SharedPreferences.Editor edit = this.f13278b.edit();
            edit.putLong(str, j2);
            edit.apply();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final Long a(String str) {
        try {
            Context g2 = b.d().g();
            if (g2 == null) {
                aa.d(f13276a, "context is null in get");
                return 0L;
            }
            if (this.f13280d && this.f13279c == null) {
                try {
                    this.f13279c = new FastKV.Builder(e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_CONFIG), "mbridge").build();
                } catch (Exception unused) {
                    this.f13279c = null;
                }
            }
            FastKV fastKV = this.f13279c;
            if (fastKV != null) {
                try {
                    return Long.valueOf(fastKV.getLong(str, 0L));
                } catch (Exception unused2) {
                    return 0L;
                }
            }
            if (this.f13278b == null && g2 != null) {
                this.f13278b = g2.getSharedPreferences("mbridge", 0);
            }
            return Long.valueOf(this.f13278b.getLong(str, 0L));
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public final int b(String str, int i2) {
        try {
            Context g2 = b.d().g();
            if (g2 == null) {
                return i2;
            }
            if (this.f13280d && this.f13279c == null) {
                try {
                    this.f13279c = new FastKV.Builder(e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_CONFIG), "mbridge").build();
                } catch (Exception unused) {
                    this.f13279c = null;
                }
            }
            FastKV fastKV = this.f13279c;
            if (fastKV != null) {
                try {
                    return fastKV.getInt(str, i2);
                } catch (Exception unused2) {
                    return i2;
                }
            }
            if (this.f13278b == null) {
                this.f13278b = g2.getSharedPreferences("mbridge", 0);
            }
            return this.f13278b.getInt(str, i2);
        } catch (Exception e2) {
            e2.printStackTrace();
            return i2;
        }
    }

    public final String b(String str) {
        try {
            Context g2 = b.d().g();
            if (g2 == null) {
                return null;
            }
            if (this.f13280d && this.f13279c == null) {
                try {
                    this.f13279c = new FastKV.Builder(e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_CONFIG), "mbridge").build();
                } catch (Exception unused) {
                    this.f13279c = null;
                }
            }
            FastKV fastKV = this.f13279c;
            if (fastKV != null) {
                try {
                    return fastKV.getString(str, "");
                } catch (Exception unused2) {
                    return "";
                }
            }
            if (this.f13278b == null && g2 != null) {
                this.f13278b = g2.getSharedPreferences("mbridge", 0);
            }
            return this.f13278b.getString(str, "");
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final void c(String str) {
        Context g2 = b.d().g();
        if (g2 == null) {
            return;
        }
        if (this.f13280d && this.f13279c == null) {
            try {
                this.f13279c = new FastKV.Builder(e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_CONFIG), "mbridge").build();
            } catch (Exception unused) {
                this.f13279c = null;
            }
        }
        FastKV fastKV = this.f13279c;
        if (fastKV != null) {
            try {
                fastKV.remove(str);
            } catch (Exception unused2) {
            }
        } else {
            if (this.f13278b == null && g2 != null) {
                this.f13278b = g2.getSharedPreferences("mbridge", 0);
            }
            this.f13278b.edit().remove(str).apply();
        }
    }
}
