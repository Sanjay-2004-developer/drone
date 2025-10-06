package com.mbridge.msdk.dycreator.wrapper;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.dycreator.binding.C7435b;
import com.mbridge.msdk.dycreator.p318a.C7380b;
import com.mbridge.msdk.dycreator.p319b.C7382a;
import com.mbridge.msdk.dycreator.p319b.EnumC7383b;
import com.mbridge.msdk.dycreator.p323e.C7447f;
import com.mbridge.msdk.dycreator.viewmodel.BaseViewModel;
import com.mbridge.msdk.dycreator.viewmodel.MBCommonViewVModel;
import com.mbridge.msdk.dycreator.viewmodel.MBRewardViewVModel;
import com.mbridge.msdk.dycreator.viewmodel.MBSplashViewVModel;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class DynamicViewCreator {

    /* renamed from: a */
    private static volatile DynamicViewCreator f19841a = null;

    /* renamed from: b */
    private static int f19842b = -201;

    private DynamicViewCreator() {
        C7380b.m24649a().m24653a(C7535b.m25216d().m25238g());
    }

    public static DynamicViewCreator getInstance() {
        if (f19841a == null) {
            synchronized (DynamicViewCreator.class) {
                if (f19841a == null) {
                    f19841a = new DynamicViewCreator();
                }
            }
        }
        return f19841a;
    }

    public void createDynamicView(DyOption dyOption, DynamicViewBackListener dynamicViewBackListener) {
        boolean z;
        BaseViewModel mBSplashViewVModel;
        boolean z2;
        if (dyOption == null) {
            dynamicViewBackListener.viewCreateFail(new C7382a(EnumC7383b.NOT_FOUND_DYNAMIC_OPTION));
            return;
        }
        if (dynamicViewBackListener == null) {
            return;
        }
        Context m25238g = C7535b.m25216d().m25238g();
        if (m25238g == null) {
            dynamicViewBackListener.viewCreateFail(new C7382a(EnumC7383b.NOT_FOUND_CONTEXT));
            return;
        }
        if (dyOption != null) {
            z = false;
            if (dyOption.getCampaignEx() == null) {
                dynamicViewBackListener.viewCreateFail(new C7382a(EnumC7383b.NOT_FOUND_CAMPAIGN));
                z2 = false;
            } else {
                z2 = true;
            }
            if (dyOption.getFile() != null || dyOption.getFileDirs() == null) {
                z = z2;
            } else {
                dynamicViewBackListener.viewCreateFail(new C7382a(EnumC7383b.BIND_DATA_FILE_OR_DIR));
            }
        } else {
            z = true;
        }
        if (z) {
            try {
                m24792a(dyOption, "create dynamic view", "start");
                View m24791a = m24791a(m25238g, dyOption);
                if (m24791a == null) {
                    dynamicViewBackListener.viewCreateFail(new C7382a(EnumC7383b.FILE_CREATE_VIEW_FILE));
                    m24792a(dyOption, "create dynamic view", C7198a.f.f17483e);
                    return;
                }
                m24792a(dyOption, "create dynamic view", "success");
                int i2 = C74611.f19843a[dyOption.getDyAdType().ordinal()];
                if (i2 == 1) {
                    mBSplashViewVModel = new MBSplashViewVModel(dyOption);
                } else if (i2 == 2) {
                    mBSplashViewVModel = new MBRewardViewVModel(dyOption);
                } else {
                    mBSplashViewVModel = new MBCommonViewVModel();
                }
                mBSplashViewVModel.setDynamicViewBackListener(dynamicViewBackListener);
                C7435b.m24713a().m24721a(mBSplashViewVModel);
                mBSplashViewVModel.setModelDataAndBind();
                m24792a(dyOption, "create dynamic view", "bind_data_done");
                dynamicViewBackListener.viewCreatedSuccess(m24791a);
            } catch (Exception e2) {
                C7712aa.m26198d("DynamicViewCreator", e2.getMessage());
                dynamicViewBackListener.viewCreateFail(new C7382a(f19842b, e2.getMessage()));
            }
        }
    }

    /* renamed from: com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator$1 */
    static /* synthetic */ class C74611 {

        /* renamed from: a */
        static final /* synthetic */ int[] f19843a;

        static {
            int[] iArr = new int[DyAdType.values().length];
            f19843a = iArr;
            try {
                iArr[DyAdType.SPLASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19843a[DyAdType.REWARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public View createDynamicView(DyOption dyOption) {
        Context m25238g;
        if (dyOption == null || (m25238g = C7535b.m25216d().m25238g()) == null) {
            return null;
        }
        return m24791a(m25238g, dyOption);
    }

    /* renamed from: a */
    private View m24791a(Context context, DyOption dyOption) {
        List<String> fileDirs;
        if (dyOption == null || (fileDirs = dyOption.getFileDirs()) == null) {
            return null;
        }
        int i2 = 0;
        ViewGroup viewGroup = null;
        int i3 = 0;
        while (i3 < fileDirs.size()) {
            try {
                if (!TextUtils.isEmpty(fileDirs.get(i3))) {
                    if (i3 == 0) {
                        viewGroup = (ViewGroup) C7447f.m24765a(context).m24767a(fileDirs.get(i3));
                    } else {
                        String str = fileDirs.get(i3);
                        if (context != null && viewGroup != null && !TextUtils.isEmpty(str)) {
                            try {
                                JSONObject jSONObject = new JSONObject(str);
                                String string = jSONObject.getString("folder_dir");
                                if (!TextUtils.isEmpty(string)) {
                                    JSONArray jSONArray = new JSONArray(jSONObject.optString("ext_template"));
                                    if (jSONArray.length() != 0) {
                                        int i4 = 0;
                                        while (i4 < jSONArray.length()) {
                                            JSONObject jSONObject2 = jSONArray.getJSONObject(i4);
                                            if (jSONObject2 != null) {
                                                View m24767a = C7447f.m24765a(context).m24767a(string + File.separator + jSONObject2.optString("name"));
                                                if (viewGroup != null && m24767a != null) {
                                                    JSONObject jSONObject3 = jSONObject2.getJSONObject(TtmlNode.TAG_LAYOUT);
                                                    if (jSONObject3 == null) {
                                                        viewGroup.addView(m24767a, 3);
                                                    } else if (context != null && viewGroup != null && m24767a != null && jSONObject3 != null) {
                                                        try {
                                                            String optString = jSONObject3.optString("parent_id");
                                                            ViewGroup viewGroup2 = !TextUtils.isEmpty(optString) ? (ViewGroup) C7447f.m24765a(context).m24766a(viewGroup, optString) : viewGroup;
                                                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewGroup2.getLayoutParams();
                                                            if (layoutParams != null) {
                                                                String optString2 = jSONObject3.optString("below", "");
                                                                if (!TextUtils.isEmpty(optString2)) {
                                                                    layoutParams.addRule(3, optString2.hashCode());
                                                                }
                                                                String optString3 = jSONObject3.optString("left_of", "");
                                                                if (!TextUtils.isEmpty(optString3)) {
                                                                    layoutParams.addRule(i2, optString3.hashCode());
                                                                }
                                                                String optString4 = jSONObject3.optString("right_of", "");
                                                                if (!TextUtils.isEmpty(optString4)) {
                                                                    layoutParams.addRule(1, optString4.hashCode());
                                                                }
                                                                int optInt = jSONObject3.optInt("index", -2);
                                                                int optInt2 = jSONObject3.optInt("visibility", -1);
                                                                if (optInt2 != -1) {
                                                                    m24767a.setVisibility(optInt2);
                                                                }
                                                                if (optInt != -2) {
                                                                    viewGroup2.addView(m24767a, optInt, layoutParams);
                                                                } else {
                                                                    viewGroup2.addView(m24767a, layoutParams);
                                                                }
                                                            }
                                                        } catch (Exception e2) {
                                                            C7712aa.m26198d("DynamicViewCreator", e2.getMessage());
                                                        }
                                                    }
                                                }
                                            }
                                            i4++;
                                            i2 = 0;
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                C7712aa.m26198d("DynamicViewCreator", e3.getMessage());
                            }
                        }
                    }
                }
                i3++;
                i2 = 0;
            } catch (Exception e4) {
                C7712aa.m26198d("DynamicViewCreator", e4.getMessage());
            }
        }
        return viewGroup;
    }

    /* renamed from: a */
    private void m24792a(DyOption dyOption, String str, String str2) {
        if (dyOption != null) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    C7701q.m26139a(C7535b.m25216d().m25238g(), dyOption.getDyAdType() + "", dyOption.getTemplateType(), str, str2, dyOption.getCampaignEx());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
