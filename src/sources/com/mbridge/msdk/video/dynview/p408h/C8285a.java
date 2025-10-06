package com.mbridge.msdk.video.dynview.p408h;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.dycreator.wrapper.DyAdType;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.dynview.C8266a;
import com.mbridge.msdk.video.dynview.C8271c;
import com.mbridge.msdk.video.dynview.p401b.C8269a;
import com.mbridge.msdk.video.dynview.p401b.C8270b;
import com.mbridge.msdk.video.dynview.p402c.EnumC8272a;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8278e;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8280g;
import com.mbridge.msdk.video.dynview.p413j.C8294c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: MBridgeUI.java */
/* renamed from: com.mbridge.msdk.video.dynview.h.a */
/* loaded from: classes4.dex */
public final class C8285a {

    /* renamed from: a */
    private static boolean f23428a = false;

    public C8285a() {
    }

    public C8285a(Context context, List<CampaignEx> list, InterfaceC8280g interfaceC8280g, Map<String, Object> map) {
        m28214a(new C8294c().m28281a(context, list), interfaceC8280g, map);
    }

    public C8285a(C8271c c8271c, InterfaceC8280g interfaceC8280g, Map<String, Object> map) {
        m28214a(c8271c, interfaceC8280g, map);
    }

    /* renamed from: a */
    private void m28214a(C8271c c8271c, final InterfaceC8280g interfaceC8280g, Map<String, Object> map) {
        View inflate;
        if (interfaceC8280g == null) {
            return;
        }
        if (c8271c == null) {
            interfaceC8280g.mo28076a(EnumC8272a.NOT_FOUND_VIEWOPTION);
            return;
        }
        if (c8271c.m28135a() == null) {
            interfaceC8280g.mo28076a(EnumC8272a.NOT_FOUND_CONTEXT);
            return;
        }
        if (TextUtils.isEmpty(c8271c.m28136b())) {
            interfaceC8280g.mo28076a(EnumC8272a.NOT_FOUND_LAYOUTNAME);
            return;
        }
        try {
            if (c8271c.m28146l() != null) {
                CampaignEx campaignEx = (c8271c.m28141g() == null || c8271c.m28141g().size() <= 0) ? null : c8271c.m28141g().get(0);
                try {
                    C7701q.m26139a(C7535b.m25216d().m25238g(), DyAdType.REWARD + "", c8271c.m28143i(), "create dynamic view", "start", campaignEx);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                inflate = DynamicViewCreator.getInstance().createDynamicView(new DyOption.Builder().campaignEx(campaignEx).fileDirs(c8271c.m28146l()).dyAdType(DyAdType.REWARD).orientation(c8271c.m28139e()).templateType(c8271c.m28143i()).build());
                if (inflate != null) {
                    f23428a = true;
                    try {
                        C7701q.m26139a(C7535b.m25216d().m25238g(), DyAdType.REWARD + "", c8271c.m28143i(), "create dynamic view", "view create done", campaignEx);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                } else {
                    f23428a = false;
                    inflate = LayoutInflater.from(c8271c.m28135a()).inflate(C7745t.m26412a(c8271c.m28135a(), c8271c.m28136b(), TtmlNode.TAG_LAYOUT), (ViewGroup) null);
                }
            } else {
                f23428a = false;
                inflate = LayoutInflater.from(c8271c.m28135a()).inflate(C7745t.m26412a(c8271c.m28135a(), c8271c.m28136b(), TtmlNode.TAG_LAYOUT), (ViewGroup) null);
            }
            if (map == null) {
                map = new HashMap<>();
            }
            map.put("is_dy_success", Boolean.valueOf(f23428a));
            C8270b.m28133a().m28134a(inflate, c8271c, map);
            C8269a.m28130a().m28131a(inflate, c8271c, map, new InterfaceC8278e() { // from class: com.mbridge.msdk.video.dynview.h.a.1
                @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8278e
                /* renamed from: a */
                public final void mo28185a(View view, List<View> list) {
                    C8266a c8266a = new C8266a();
                    c8266a.m28123a(view);
                    c8266a.m28124a(list);
                    c8266a.m28125a(C8285a.f23428a);
                    interfaceC8280g.mo28075a(c8266a);
                }

                @Override // com.mbridge.msdk.video.dynview.p404e.InterfaceC8278e
                /* renamed from: a */
                public final void mo28186a(EnumC8272a enumC8272a) {
                    interfaceC8280g.mo28076a(enumC8272a);
                }
            });
        } catch (Exception e4) {
            C7712aa.m26198d("MBridgeUI", e4.getMessage());
            if (interfaceC8280g != null) {
                interfaceC8280g.mo28076a(EnumC8272a.VIEW_CREATE_ERROR);
            }
        }
    }
}
