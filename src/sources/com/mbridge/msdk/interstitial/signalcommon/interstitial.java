package com.mbridge.msdk.interstitial.signalcommon;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.interstitial.p358b.C7764a;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.mbsignalcommon.windvane.AbsFeedBackForH5;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class interstitial extends AbsFeedBackForH5 {

    /* renamed from: d */
    private static final String f21364d = "com.mbridge.msdk.interstitial.signalcommon.interstitial";

    /* renamed from: e */
    private Object f21365e;

    public void getInfo(Object obj, String str) {
        MBInterstitialActivity mBInterstitialActivity;
        try {
            this.f21365e = obj;
            if (this.f21942a == null) {
                m26593a();
                return;
            }
            int m26589a = m26589a(this.f21942a);
            if (TextUtils.isEmpty(m26594b())) {
                m26593a();
                return;
            }
            try {
                if (m26589a == 1) {
                    try {
                        if (this.f21942a != null && m26589a(this.f21942a) == 1) {
                            try {
                                MBInterstitialActivity mBInterstitialActivity2 = (MBInterstitialActivity) this.f21942a;
                                if (mBInterstitialActivity2 != null) {
                                    mBInterstitialActivity2.hideLoading();
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    try {
                        if (this.f21942a != null && m26589a(this.f21942a) == 1 && (mBInterstitialActivity = (MBInterstitialActivity) this.f21942a) != null) {
                            mBInterstitialActivity.showWebView();
                        }
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                    if (this.f21942a == null) {
                        m26593a();
                        return;
                    }
                    if (m26589a(this.f21942a) != 1) {
                        m26593a();
                        return;
                    }
                    if (this.f21942a instanceof MBInterstitialActivity) {
                        ((MBInterstitialActivity) this.f21942a).mIsMBPage = true;
                    }
                    final String m26594b = m26594b();
                    if (TextUtils.isEmpty(m26594b)) {
                        m26593a();
                        return;
                    }
                    final List<CampaignEx> m26592a = m26592a(m26594b);
                    if (m26592a != null) {
                        String m26591a = m26591a(m26592a);
                        if (TextUtils.isEmpty(m26591a)) {
                            m26593a();
                            return;
                        }
                        C7883g.m27078a().m27081a(obj, m26591a);
                        try {
                            if (!TextUtils.isEmpty(m26594b) && m26592a != null && m26592a.size() != 0) {
                                for (int i2 = 0; i2 < m26592a.size(); i2++) {
                                    CampaignEx campaignEx = m26592a.get(i2);
                                    if (campaignEx != null) {
                                        C7608d.m25660a(m26594b, campaignEx, "interstitial");
                                    }
                                }
                            }
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                        try {
                            if (!TextUtils.isEmpty(m26594b) && m26592a != null && m26592a.size() != 0) {
                                new Thread(new Runnable() { // from class: com.mbridge.msdk.interstitial.signalcommon.interstitial.2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        for (int i3 = 0; i3 < m26592a.size(); i3++) {
                                            CampaignEx campaignEx2 = (CampaignEx) m26592a.get(i3);
                                            if (campaignEx2 != null) {
                                                C7549k.m25353a(C7546h.m25341a(interstitial.this.f21942a)).m25359b(campaignEx2.getId());
                                            }
                                        }
                                    }
                                }).start();
                            }
                        } catch (Exception e6) {
                            e6.printStackTrace();
                        }
                        try {
                            new Thread(new Runnable() { // from class: com.mbridge.msdk.interstitial.signalcommon.interstitial.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C7764a m26548a = C7764a.m26548a();
                                    if (m26548a != null) {
                                        m26548a.m26552a(m26592a, m26594b);
                                    }
                                }
                            }).start();
                            return;
                        } catch (Exception e7) {
                            e7.printStackTrace();
                            return;
                        }
                    }
                    m26593a();
                }
            } catch (Exception e8) {
                e8.printStackTrace();
                m26593a();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            m26593a();
        }
    }

    public void install(Object obj, String str) {
        try {
            if (this.f21942a != null && (this.f21942a instanceof MBInterstitialActivity)) {
                ((MBInterstitialActivity) this.f21942a).clickTracking();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void openURL(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("url");
            int optInt = jSONObject.optInt("type");
            if (optInt == 1) {
                C7361b.m24532a(this.f21942a, optString);
            } else if (optInt == 2) {
                C7361b.m24534b(this.f21942a, optString);
            }
        } catch (JSONException e2) {
            C7712aa.m26198d(f21364d, e2.getMessage());
        } catch (Throwable th) {
            C7712aa.m26198d(f21364d, th.getMessage());
        }
    }

    /* renamed from: a */
    private void m26593a() {
        try {
            C7883g.m27078a().m27081a(this.f21365e, "");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private List<CampaignEx> m26592a(String str) {
        try {
            if (TextUtils.isEmpty(str) || C7764a.m26548a() == null) {
                return null;
            }
            return C7764a.m26548a().m26549a(str, 1);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private String m26591a(List<CampaignEx> list) {
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0) {
                return "";
            }
            JSONArray parseCamplistToJson = CampaignEx.parseCamplistToJson(list);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("campaignList", parseCamplistToJson);
            String jSONObject2 = jSONObject.toString();
            return !TextUtils.isEmpty(jSONObject2) ? Base64.encodeToString(jSONObject2.getBytes(), 2) : "";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public List<String> getExcludeIdList(String str) {
        Exception e2;
        ArrayList arrayList;
        try {
        } catch (Exception e3) {
            e2 = e3;
            arrayList = null;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String optString = new JSONObject(str).optString(C7663d.f20790c);
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray(optString);
        if (jSONArray.length() <= 0) {
            return null;
        }
        arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                if (!TextUtils.isEmpty(jSONArray.optString(i2))) {
                    arrayList.add(jSONArray.optString(i2));
                }
            } catch (Exception e4) {
                e2 = e4;
                e2.printStackTrace();
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private int m26589a(Context context) {
        return (context == null || !(context instanceof MBInterstitialActivity)) ? -1 : 1;
    }

    /* renamed from: b */
    private String m26594b() {
        MBInterstitialActivity mBInterstitialActivity;
        String str = null;
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (this.f21942a == null) {
            return null;
        }
        if (m26589a(this.f21942a) == 1) {
            try {
                if (this.f21942a != null && (this.f21942a instanceof MBInterstitialActivity) && (mBInterstitialActivity = (MBInterstitialActivity) this.f21942a) != null) {
                    str = mBInterstitialActivity.mUnitid;
                    return str;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return str;
    }
}
