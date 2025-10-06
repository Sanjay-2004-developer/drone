package com.mbridge.msdk.video.dynview.j;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.k;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.video.dynview.c;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ViewOptionWrapper.java */
/* loaded from: classes4.dex */
public final class c {
    private String a(int i2) {
        return i2 != 3 ? i2 != 302 ? i2 != 802 ? i2 != 904 ? "mbridge_reward_layer_floor" : "mbridge_reward_layer_floor_904" : "mbridge_reward_layer_floor_802" : "mbridge_reward_layer_floor_302" : "mbridge_reward_layer_floor_bottom";
    }

    public final com.mbridge.msdk.video.dynview.c a(Context context, List<CampaignEx> list) {
        String str;
        int i2;
        int i3;
        if (list == null) {
            return null;
        }
        try {
            float i4 = af.i(com.mbridge.msdk.foundation.controller.b.d().g());
            float h2 = af.h(com.mbridge.msdk.foundation.controller.b.d().g());
            List<String> arrayList = new ArrayList<>();
            if (list.size() <= 0 || list.get(0) == null) {
                str = "";
                i2 = 1;
                i3 = 0;
            } else {
                CampaignEx campaignEx = list.get(0);
                i2 = (campaignEx == null || campaignEx.getRewardTemplateMode() == null) ? 1 : campaignEx.getRewardTemplateMode().c();
                i3 = list.get(0).getMof_tplid();
                str = list.get(0).getMof_template_url();
            }
            if (i3 != 0 && !TextUtils.isEmpty(str)) {
                arrayList = y.b(k.a(0, i3 + "", str), "template_" + i3 + "_" + i2);
            }
            String str2 = "mbridge_same_choice_one_layout_portrait";
            if (i2 != 1) {
                if (i2 != 2) {
                    if (context.getResources().getConfiguration().orientation == 2) {
                        str2 = "mbridge_same_choice_one_layout_landscape";
                        i2 = 2;
                    } else {
                        i2 = 1;
                    }
                } else {
                    str2 = "mbridge_same_choice_one_layout_landscape";
                }
            }
            return new c.a().a(context).a(str2).a(1).a(h2).b(i4).a(list).b(i2).b(arrayList).a();
        } catch (Exception e2) {
            aa.d("ViewOptionWrapper", e2.getMessage());
            return null;
        }
    }

    public final com.mbridge.msdk.video.dynview.c a(View view, CampaignEx campaignEx) {
        String str;
        String str2;
        String str3;
        boolean z;
        if (campaignEx == null) {
            return null;
        }
        try {
            List<String> arrayList = new ArrayList<>();
            int i2 = 102;
            if (campaignEx != null) {
                str = campaignEx.getCampaignUnitId();
                if (campaignEx.getRewardTemplateMode() != null) {
                    i2 = campaignEx.getRewardTemplateMode().b();
                    str2 = campaignEx.getRewardTemplateMode().e();
                } else {
                    str2 = "";
                }
                str3 = a(i2);
                z = com.mbridge.msdk.video.dynview.i.a.a(str2);
            } else {
                str = "";
                str2 = str;
                str3 = str2;
                z = false;
            }
            com.mbridge.msdk.videocommon.d.c a2 = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), str, false);
            int g2 = a2 != null ? a2.g() : 0;
            if (i2 != 0 && !TextUtils.isEmpty(str2)) {
                String a3 = k.a(1, i2 + "", str2);
                StringBuilder sb = new StringBuilder("template_");
                sb.append(i2);
                arrayList = y.b(a3, sb.toString());
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(campaignEx);
            return new c.a().a(str3).a(i2).a(arrayList2).a(view.getContext()).a(view).c(g2).b(w.h(view.getContext())).d(i2).a(z).b(arrayList).e(campaignEx.getDynamicTempCode()).a();
        } catch (Exception e2) {
            aa.d("ViewOptionWrapper", e2.getMessage());
            return null;
        }
    }

    public final com.mbridge.msdk.video.dynview.c b(View view, CampaignEx campaignEx) {
        String campaignUnitId;
        String a2;
        if (campaignEx == null) {
            return null;
        }
        if (campaignEx != null) {
            try {
                campaignUnitId = campaignEx.getCampaignUnitId();
                a2 = a(3);
            } catch (Exception e2) {
                aa.d("ViewOptionWrapper", e2.getMessage());
                return null;
            }
        } else {
            campaignUnitId = "";
            a2 = "";
        }
        com.mbridge.msdk.videocommon.d.c a3 = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), campaignUnitId, false);
        int g2 = a3 != null ? a3.g() : 0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        return new c.a().a(a2).a(3).a(arrayList).a(view.getContext()).a(view).c(g2).b(w.h(view.getContext())).d(3).a();
    }

    public final com.mbridge.msdk.video.dynview.c a(Context context, CampaignEx campaignEx, int i2, String str) {
        if (campaignEx == null) {
            return null;
        }
        try {
            int h2 = w.h(context);
            String str2 = h2 == 1 ? "mbridge_reward_end_card_layout_portrait" : "mbridge_reward_end_card_layout_landscape";
            List<String> arrayList = new ArrayList<>();
            if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
                arrayList = y.b(k.a(2, i2 + "", campaignEx.getendcard_url()), "template_" + str + h2);
            }
            return new c.a().a(str2).a(4).a(context).b(w.h(context)).b(arrayList).e(campaignEx.getDynamicTempCode()).d(i2).b(str).a();
        } catch (Exception e2) {
            aa.d("ViewOptionWrapper", e2.getMessage());
            return null;
        }
    }

    public final com.mbridge.msdk.video.dynview.c b(Context context, List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    float i2 = af.i(com.mbridge.msdk.foundation.controller.b.d().g());
                    float h2 = af.h(com.mbridge.msdk.foundation.controller.b.d().g());
                    List<String> arrayList = new ArrayList<>();
                    int dynamicTempCode = list.get(0).getDynamicTempCode();
                    int mof_tplid = list.get(0).getMof_tplid();
                    String mof_template_url = list.get(0).getMof_template_url();
                    int h3 = w.h(context);
                    if (mof_tplid != 0 && !TextUtils.isEmpty(mof_template_url)) {
                        arrayList = y.b(k.a(0, mof_tplid + "", mof_template_url), "template_" + mof_tplid + "_" + h3);
                    }
                    return new c.a().a(h3 == 1 ? "mbridge_order_layout_list_portrait" : "mbridge_order_layout_list_landscape").a(5).a(context).a(h2).b(i2).a(list).b(h3).b(arrayList).e(dynamicTempCode).d(dynamicTempCode).a();
                }
            } catch (Exception e2) {
                aa.d("ViewOptionWrapper", e2.getMessage());
            }
        }
        return null;
    }
}
