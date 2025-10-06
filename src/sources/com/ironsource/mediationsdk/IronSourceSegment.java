package com.ironsource.mediationsdk;

import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class IronSourceSegment {
    public static final String AGE = "age";
    public static final String GENDER = "gen";
    public static final String IAPT = "iapt";
    public static final String LEVEL = "lvl";
    public static final String PAYING = "pay";
    public static final String USER_CREATION_DATE = "ucd";

    /* renamed from: m */
    private static final String f15027m = "segName";

    /* renamed from: a */
    private String f15028a;

    /* renamed from: g */
    private String f15034g;

    /* renamed from: b */
    private int f15029b = 999999;

    /* renamed from: c */
    private double f15030c = 999999.99d;

    /* renamed from: d */
    private final String f15031d = "custom";

    /* renamed from: e */
    private final int f15032e = 5;

    /* renamed from: f */
    private int f15033f = -1;

    /* renamed from: h */
    private int f15035h = -1;

    /* renamed from: i */
    private AtomicBoolean f15036i = null;

    /* renamed from: j */
    private double f15037j = -1.0d;

    /* renamed from: k */
    private long f15038k = 0;

    /* renamed from: l */
    private ArrayList<Pair<String, String>> f15039l = new ArrayList<>();

    /* renamed from: a */
    private boolean m20770a(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^[a-zA-Z0-9]*$");
    }

    /* renamed from: a */
    private boolean m20771a(String str, int i2, int i3) {
        return str != null && str.length() >= i2 && str.length() <= i3;
    }

    public int getAge() {
        return this.f15033f;
    }

    public String getGender() {
        return this.f15034g;
    }

    public double getIapt() {
        return this.f15037j;
    }

    public AtomicBoolean getIsPaying() {
        return this.f15036i;
    }

    public int getLevel() {
        return this.f15035h;
    }

    public ArrayList<Pair<String, String>> getSegmentData() {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        if (this.f15033f != -1) {
            arrayList.add(new Pair<>(AGE, this.f15033f + ""));
        }
        if (!TextUtils.isEmpty(this.f15034g)) {
            arrayList.add(new Pair<>(GENDER, this.f15034g));
        }
        if (this.f15035h != -1) {
            arrayList.add(new Pair<>(LEVEL, this.f15035h + ""));
        }
        if (this.f15036i != null) {
            arrayList.add(new Pair<>(PAYING, this.f15036i + ""));
        }
        if (this.f15037j != -1.0d) {
            arrayList.add(new Pair<>(IAPT, this.f15037j + ""));
        }
        if (this.f15038k != 0) {
            arrayList.add(new Pair<>(USER_CREATION_DATE, this.f15038k + ""));
        }
        if (!TextUtils.isEmpty(this.f15028a)) {
            arrayList.add(new Pair<>(f15027m, this.f15028a));
        }
        arrayList.addAll(this.f15039l);
        return arrayList;
    }

    public String getSegmentName() {
        return this.f15028a;
    }

    public long getUcd() {
        return this.f15038k;
    }

    public void setAge(int i2) {
        if (i2 > 0 && i2 <= 199) {
            this.f15033f = i2;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setAge( " + i2 + " ) age must be between 1-199", 2);
    }

    public void setCustom(String str, String str2) {
        try {
            if (m20770a(str) && m20770a(str2) && m20771a(str, 1, 32) && m20771a(str2, 1, 32)) {
                String str3 = "custom_" + str;
                if (this.f15039l.size() >= 5) {
                    this.f15039l.remove(0);
                }
                this.f15039l.add(new Pair<>(str3, str2));
                return;
            }
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setCustom( " + str + " , " + str2 + " ) key and value must be alphanumeric and 1-32 in length", 2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void setGender(String str) {
        if (!TextUtils.isEmpty(str) && (StringUtils.toLowerCase(str).equals("male") || StringUtils.toLowerCase(str).equals("female"))) {
            this.f15034g = str;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setGender( " + str + " ) is invalid", 2);
    }

    public void setIAPTotal(double d2) {
        if (d2 > 0.0d && d2 < this.f15030c) {
            this.f15037j = Math.floor(d2 * 100.0d) / 100.0d;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setIAPTotal( " + d2 + " ) iapt must be between 0-" + this.f15030c, 2);
    }

    public void setIsPaying(boolean z) {
        if (this.f15036i == null) {
            this.f15036i = new AtomicBoolean();
        }
        this.f15036i.set(z);
    }

    public void setLevel(int i2) {
        if (i2 > 0 && i2 < this.f15029b) {
            this.f15035h = i2;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setLevel( " + i2 + " ) level must be between 1-" + this.f15029b, 2);
    }

    public void setSegmentName(String str) {
        if (m20770a(str) && m20771a(str, 1, 32)) {
            this.f15028a = str;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setSegmentName( " + str + " ) segment name must be alphanumeric and 1-32 in length", 2);
    }

    public void setUserCreationDate(long j2) {
        if (j2 > 0) {
            this.f15038k = j2;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setUserCreationDate( " + j2 + " ) is an invalid timestamp", 2);
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        Iterator<Pair<String, String>> it = getSegmentData().iterator();
        while (it.hasNext()) {
            Pair<String, String> next = it.next();
            try {
                jSONObject.put((String) next.first, next.second);
            } catch (JSONException e2) {
                IronLog.INTERNAL.error("exception " + e2.getMessage());
            }
        }
        return jSONObject;
    }
}
