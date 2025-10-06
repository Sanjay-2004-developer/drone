package com.mbridge.msdk.nativex.listener;

import android.content.Context;
import androidx.viewpager.widget.ViewPager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public class RollingPagerListenrt implements ViewPager.OnPageChangeListener {
    private NativeListener.FilpListener FilpListening;
    private List<Frame> frames;
    private List<Integer> list = new ArrayList();
    private C7700p reportController;
    private String unit_id;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i2, float f2, int i3) {
    }

    public void setFilpListening(NativeListener.FilpListener filpListener) {
        this.FilpListening = filpListener;
    }

    public void setCampList(List<Frame> list, Context context, String str) {
        this.frames = list;
        this.reportController = new C7700p(context, 2);
        this.unit_id = str;
        this.list.clear();
        reportRollBC(0);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i2) {
        reportRollBC(i2);
    }

    public void reportRollBC(int i2) {
        NativeListener.FilpListener filpListener = this.FilpListening;
        if (filpListener != null) {
            filpListener.filpEvent(i2);
        }
        if (this.list.contains(Integer.valueOf(i2))) {
            return;
        }
        this.list.add(Integer.valueOf(i2));
        Frame frame = this.frames.get(i2);
        List<CampaignEx> campaigns = frame.getCampaigns();
        if (campaigns == null || campaigns.isEmpty()) {
            return;
        }
        CampaignEx campaignEx = campaigns.get(0);
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < campaigns.size(); i3++) {
            campaignEx = campaigns.get(i3);
            if (i3 == campaigns.size() - 1) {
                sb.append(campaignEx.getId());
            } else {
                sb.append(campaignEx.getId() + ",");
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("rid_n", campaignEx.getRequestId());
        hashMap.put("frame_id", (i2 + 1) + "");
        hashMap.put("template", Integer.valueOf(frame.getTemplate()));
        hashMap.put("cids", sb.toString());
        hashMap.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.unit_id);
        String m26129a = C7701q.m26129a("2000005", hashMap);
        if (C7695k.m26035a().m26047c()) {
            C7695k.m26035a().m26045a(m26129a);
        } else {
            this.reportController.m26119a("native_rollbc", m26129a, this.unit_id, frame);
        }
    }
}
