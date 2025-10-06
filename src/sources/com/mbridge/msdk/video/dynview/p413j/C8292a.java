package com.mbridge.msdk.video.dynview.p413j;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.MBHeatLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7737l;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.video.dynview.C8271c;
import com.mbridge.msdk.video.dynview.ordercamp.p414a.C8308a;
import com.mbridge.msdk.video.dynview.p401b.C8269a;
import com.mbridge.msdk.video.dynview.p402c.EnumC8272a;
import com.mbridge.msdk.video.dynview.p403d.InterfaceC8273a;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8276c;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8277d;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8278e;
import com.mbridge.msdk.video.dynview.p407g.C8284a;
import com.mbridge.msdk.video.dynview.p408h.C8286b;
import com.mbridge.msdk.video.dynview.p409i.p410a.C8288a;
import com.mbridge.msdk.video.dynview.p409i.p412c.C8291b;
import com.mbridge.msdk.video.dynview.p409i.p412c.InterfaceC8290a;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.video.module.p417b.C8391a;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: DataEnergizeWrapper.java */
/* renamed from: com.mbridge.msdk.video.dynview.j.a */
/* loaded from: classes4.dex */
public final class C8292a {

    /* renamed from: j */
    private static boolean f23459j = false;

    /* renamed from: b */
    private C8291b f23461b;

    /* renamed from: c */
    private Map<String, Bitmap> f23462c;

    /* renamed from: d */
    private volatile boolean f23463d;

    /* renamed from: e */
    private String f23464e = "#FFFFFFFF";

    /* renamed from: f */
    private String f23465f = "#60000000";

    /* renamed from: g */
    private String f23466g = "#FF5F5F5F";

    /* renamed from: h */
    private String f23467h = "#90ECECEC";

    /* renamed from: i */
    private volatile long f23468i = 0;

    /* renamed from: k */
    private InterfaceC8290a f23469k = null;

    /* renamed from: l */
    private boolean f23470l = false;

    /* renamed from: m */
    private int f23471m = 0;

    /* renamed from: a */
    public InterfaceC8273a f23460a = new InterfaceC8273a() { // from class: com.mbridge.msdk.video.dynview.j.a.1
        @Override // com.mbridge.msdk.video.dynview.p403d.InterfaceC8273a
        /* renamed from: a */
        public final void mo28178a() {
            if (!C8292a.this.f23470l || C8292a.this.f23461b == null) {
                return;
            }
            C8292a.this.f23461b.m28242a(C8292a.this.f23471m * 1000, C8292a.this.f23469k);
            C8292a.this.f23470l = false;
        }

        @Override // com.mbridge.msdk.video.dynview.p403d.InterfaceC8273a
        /* renamed from: b */
        public final void mo28179b() {
            if (C8292a.this.f23461b != null) {
                C8292a.this.f23461b.m28244b();
                C8292a.this.f23470l = true;
            }
        }

        @Override // com.mbridge.msdk.video.dynview.p403d.InterfaceC8273a
        /* renamed from: c */
        public final void mo28180c() {
            if (C8292a.this.f23461b != null) {
                C8292a.this.f23461b.m28244b();
                C8292a.this.f23470l = true;
            }
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:102:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x03d4  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m28270a(com.mbridge.msdk.video.dynview.C8271c r32, android.view.View r33, final java.util.Map r34, com.mbridge.msdk.video.dynview.p404e.InterfaceC8278e r35) {
        /*
            Method dump skipped, instructions count: 1007
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.dynview.p413j.C8292a.m28270a(com.mbridge.msdk.video.dynview.c, android.view.View, java.util.Map, com.mbridge.msdk.video.dynview.e.e):void");
    }

    /* renamed from: b */
    public final void m28271b(C8271c c8271c, View view, Map map, InterfaceC8278e interfaceC8278e) {
        if (interfaceC8278e == null) {
            return;
        }
        if (c8271c == null) {
            interfaceC8278e.mo28186a(EnumC8272a.NOT_FOUND_VIEWOPTION);
            return;
        }
        if (map != null && map.containsKey("is_dy_success")) {
            f23459j = ((Boolean) map.get("is_dy_success")).booleanValue();
        }
        boolean z = f23459j;
        LinearLayout linearLayout = z ? (LinearLayout) view.findViewById(m28247a(z, "mbridge_reward_heat_mllv")) : null;
        ImageView imageView = (ImageView) view.findViewById(m28247a(f23459j, "mbridge_reward_icon_riv"));
        TextView textView = (TextView) view.findViewById(m28247a(f23459j, "mbridge_reward_title_tv"));
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(m28247a(f23459j, "mbridge_reward_stars_mllv"));
        TextView textView2 = (TextView) view.findViewById(m28247a(f23459j, "mbridge_reward_click_tv"));
        ImageView imageView2 = (ImageView) view.findViewById(m28247a(f23459j, "mbridge_videoview_bg"));
        TextView textView3 = (TextView) view.findViewById(m28247a(f23459j, "mbridge_reward_desc_tv"));
        List<View> arrayList = new ArrayList<>();
        List<CampaignEx> m28141g = c8271c.m28141g();
        if (m28141g != null && m28141g.size() > 0) {
            CampaignEx campaignEx = m28141g.get(0);
            if (campaignEx != null) {
                if (imageView != null) {
                    if (f23459j) {
                        if (imageView instanceof MBCusRoundImageView) {
                            ((MBCusRoundImageView) imageView).setCustomBorder(30, 30, 30, 30, 10, -1);
                        }
                    } else {
                        ((RoundImageView) imageView).setBorderRadius(10);
                    }
                    m28255a(campaignEx.getIconUrl(), imageView);
                }
                if (textView != null) {
                    textView.setText(campaignEx.getAppName());
                }
                if (textView3 != null) {
                    textView3.setText(campaignEx.getAppDesc());
                }
                if (linearLayout2 != null) {
                    double rating = campaignEx.getRating();
                    if (rating <= 0.0d) {
                        rating = 5.0d;
                    }
                    if (f23459j) {
                        if (linearLayout2 != null && (linearLayout2 instanceof MBStarLevelLayoutView)) {
                            MBStarLevelLayoutView mBStarLevelLayoutView = (MBStarLevelLayoutView) linearLayout2;
                            mBStarLevelLayoutView.setRating((int) rating);
                            mBStarLevelLayoutView.setOrientation(0);
                        }
                        if (linearLayout != null && (linearLayout instanceof MBHeatLevelLayoutView)) {
                            ((MBHeatLevelLayoutView) linearLayout).setHeatCount(campaignEx.getNumberRating());
                        }
                    } else {
                        ((MBridgeLevelLayoutView) linearLayout2).setRatingAndUser(rating, campaignEx.getNumberRating());
                    }
                }
                if (textView2 != null) {
                    textView2.setText(campaignEx.getAdCall());
                }
                int m28142h = c8271c.m28142h();
                if (m28142h == 102 || m28142h == 202 || m28142h == 302) {
                    if (textView2 != null) {
                        arrayList.add(textView2);
                    }
                } else if (m28142h != 802) {
                    if (m28142h == 904 && c8271c.m28145k()) {
                        arrayList.add(view);
                    }
                } else {
                    if (imageView != null) {
                        arrayList.add(imageView);
                    }
                    if (textView2 != null) {
                        arrayList.add(textView2);
                    }
                    m28250a(imageView2, campaignEx.getImageUrl(), m28142h);
                }
                interfaceC8278e.mo28185a(view, arrayList);
                return;
            }
            interfaceC8278e.mo28186a(EnumC8272a.CAMPAIGNEX_IS_NULL);
            return;
        }
        interfaceC8278e.mo28186a(EnumC8272a.CAMPAIGNEX_IS_NULL);
    }

    /* renamed from: a */
    public final void m28269a(C8271c c8271c, View view, InterfaceC8278e interfaceC8278e) {
        if (interfaceC8278e == null) {
            return;
        }
        if (c8271c == null) {
            interfaceC8278e.mo28186a(EnumC8272a.NOT_FOUND_VIEWOPTION);
            return;
        }
        try {
            ImageView imageView = (ImageView) view.findViewById(C7745t.m26412a(C7535b.m25216d().m25238g(), "mbridge_iv_adbanner_bg", "id"));
            if (imageView != null) {
                imageView.setBackgroundColor(Color.parseColor(this.f23467h));
            }
            ImageView imageView2 = (ImageView) view.findViewById(C7745t.m26412a(C7535b.m25216d().m25238g(), "mbridge_iv_adbanner", "id"));
            if (imageView2 != null) {
                imageView2.setBackgroundColor(Color.parseColor(this.f23467h));
            }
            interfaceC8278e.mo28185a(view, new ArrayList());
        } catch (Exception e2) {
            C7712aa.m26192a("DataEnergizeWrapper", e2.getMessage());
            interfaceC8278e.mo28186a(EnumC8272a.NOT_FOUND_VIEWOPTION);
        }
    }

    /* renamed from: c */
    public final void m28272c(C8271c c8271c, View view, final Map map, InterfaceC8278e interfaceC8278e) {
        try {
            if (this.f23462c == null) {
                this.f23462c = new HashMap();
            }
            final List<CampaignEx> m28141g = c8271c.m28141g();
            if (view.getContext() == null) {
                interfaceC8278e.mo28186a(EnumC8272a.NOT_FOUND_CONTEXT);
                return;
            }
            if (map != null && map.containsKey("is_dy_success")) {
                f23459j = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            ListView listView = (ListView) view.findViewById(m28247a(f23459j, "mbridge_order_view_lv"));
            GridView gridView = (GridView) view.findViewById(m28247a(f23459j, "mbridge_order_view_h_lv"));
            ImageView imageView = (ImageView) view.findViewById(m28247a(f23459j, "mbridge_order_view_iv_close"));
            C8308a c8308a = new C8308a(m28141g);
            if (c8271c.m28139e() == 1) {
                if (listView != null) {
                    if (listView != null && c8271c != null) {
                        try {
                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) listView.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = -1;
                                float m28137c = (c8271c.m28137c() - C7717af.m26267b(C7535b.m25216d().m25238g(), 720.0f)) / 2.0f;
                                int m26267b = C7717af.m26267b(C7535b.m25216d().m25238g(), 10.0f);
                                int i2 = (int) m28137c;
                                layoutParams.setMargins(m26267b, i2, m26267b, i2);
                                listView.setLayoutParams(layoutParams);
                            }
                        } catch (Exception e2) {
                            C7712aa.m26198d("DataEnergizeWrapper", e2.getMessage());
                        }
                    }
                    listView.setAdapter((ListAdapter) c8308a);
                    listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.mbridge.msdk.video.dynview.j.a.6
                        @Override // android.widget.AdapterView.OnItemClickListener
                        public final void onItemClick(AdapterView<?> adapterView, View view2, int i3, long j2) {
                            C8292a.m28254a(C8292a.this, map, m28141g, i3);
                        }
                    });
                }
            } else if (gridView != null) {
                int m28138d = (int) c8271c.m28138d();
                int size = m28138d / m28141g.size();
                int i3 = size / 9;
                int i4 = i3 / 2;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) gridView.getLayoutParams();
                layoutParams2.width = m28138d - (i3 * 2);
                gridView.setLayoutParams(layoutParams2);
                gridView.setColumnWidth((size - i3) - (i4 / 2));
                gridView.setHorizontalSpacing(i4);
                gridView.setStretchMode(0);
                gridView.setNumColumns(m28141g.size());
                gridView.setAdapter((ListAdapter) c8308a);
                gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.mbridge.msdk.video.dynview.j.a.7
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView<?> adapterView, View view2, int i5, long j2) {
                        C8292a.m28254a(C8292a.this, map, m28141g, i5);
                    }
                });
            }
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.dynview.j.a.8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        C8292a.m28253a(C8292a.this, map);
                    }
                });
            }
            if (interfaceC8278e != null) {
                interfaceC8278e.mo28185a(view, null);
            }
        } catch (Exception unused) {
            if (interfaceC8278e != null) {
                interfaceC8278e.mo28186a(EnumC8272a.NOT_FOUND_VIEWOPTION);
            }
        }
    }

    /* renamed from: a */
    private void m28255a(String str, ImageView imageView) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        m28250a(imageView, str, -1);
    }

    /* renamed from: a */
    private void m28250a(ImageView imageView, String str, int i2) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        C7617b.m25692a(imageView.getContext()).m25705a(str, new AnonymousClass9(i2, imageView));
    }

    /* compiled from: DataEnergizeWrapper.java */
    /* renamed from: com.mbridge.msdk.video.dynview.j.a$9, reason: invalid class name */
    final class AnonymousClass9 implements InterfaceC7618c {

        /* renamed from: a */
        final /* synthetic */ int f23500a;

        /* renamed from: b */
        final /* synthetic */ ImageView f23501b;

        AnonymousClass9(int i2, ImageView imageView) {
            this.f23500a = i2;
            this.f23501b = imageView;
        }

        @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
        public final void onSuccessLoad(final Bitmap bitmap, String str) {
            if (bitmap != null && !bitmap.isRecycled()) {
                int i2 = this.f23500a;
                if (i2 == 501 || i2 == 802) {
                    C7630b.m25754d().execute(new Runnable() { // from class: com.mbridge.msdk.video.dynview.j.a.9.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                final Bitmap m26368a = C7737l.m26368a(bitmap, 10);
                                AnonymousClass9.this.f23501b.post(new Runnable() { // from class: com.mbridge.msdk.video.dynview.j.a.9.1.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        AnonymousClass9.this.f23501b.setImageBitmap(m26368a);
                                    }
                                });
                            } catch (Exception e2) {
                                C7712aa.m26198d("DataEnergizeWrapper", e2.getMessage());
                            }
                        }
                    });
                    return;
                } else {
                    this.f23501b.setImageBitmap(bitmap);
                    return;
                }
            }
            int m26412a = C7745t.m26412a(this.f23501b.getContext(), "mbridge_icon_play_bg", "drawable");
            this.f23501b.setBackgroundColor(Color.parseColor(C8292a.this.f23466g));
            this.f23501b.setImageResource(m26412a);
            this.f23501b.setScaleType(ImageView.ScaleType.CENTER);
        }

        @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
        public final void onFailedLoad(String str, String str2) {
            try {
                int m26412a = C7745t.m26412a(this.f23501b.getContext(), "mbridge_icon_play_bg", "drawable");
                this.f23501b.setBackgroundColor(Color.parseColor(C8292a.this.f23466g));
                this.f23501b.setImageResource(m26412a);
                this.f23501b.setScaleType(ImageView.ScaleType.CENTER);
            } catch (Exception e2) {
                C7712aa.m26192a("DataEnergizeWrapper", e2.getMessage());
            }
        }
    }

    /* renamed from: a */
    private void m28256a(final String str, final ImageView imageView, final C8271c c8271c, final View view) {
        C7617b.m25692a(imageView.getContext()).m25705a(str, new InterfaceC7618c() { // from class: com.mbridge.msdk.video.dynview.j.a.10
            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onFailedLoad(String str2, String str3) {
            }

            @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
            public final void onSuccessLoad(Bitmap bitmap, String str2) {
                ImageView imageView2;
                if (bitmap == null || bitmap.isRecycled() || (imageView2 = imageView) == null) {
                    return;
                }
                imageView2.setImageBitmap(bitmap);
                if (C8292a.this.f23462c != null) {
                    C8292a.this.f23462c.put(SameMD5.getMD5(str), bitmap);
                    C8292a.m28252a(C8292a.this, c8271c, view);
                }
            }
        });
        try {
            Bitmap m28249a = m28249a();
            if (m28249a == null || m28249a.isRecycled()) {
                return;
            }
            m28251a(c8271c, view);
        } catch (Exception e2) {
            C7712aa.m26198d("DataEnergizeWrapper", e2.getMessage());
        }
    }

    /* renamed from: a */
    private int m28247a(boolean z, String str) {
        try {
            if (z) {
                if (TextUtils.isEmpty(str)) {
                    return -1;
                }
                return str.hashCode();
            }
            return C7745t.m26412a(C7535b.m25216d().m25238g(), str, "id");
        } catch (Exception e2) {
            C7712aa.m26198d("DataEnergizeWrapper", e2.getMessage());
            return -1;
        }
    }

    /* renamed from: a */
    private Bitmap m28249a() {
        Bitmap bitmap = null;
        try {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_4444);
            bitmap.eraseColor(Color.parseColor(this.f23467h));
            return bitmap;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return bitmap;
            }
            e2.printStackTrace();
            return bitmap;
        }
    }

    /* renamed from: a */
    private void m28251a(C8271c c8271c, View view) {
        C8284a.a m28195a = C8284a.m28195a();
        m28195a.m28208a(c8271c.m28139e()).mo28210a(true);
        if (c8271c.m28139e() != 2) {
            m28195a.m28207a(c8271c.m28138d()).mo28212b(c8271c.m28137c());
        } else if (c8271c.m28138d() > c8271c.m28137c()) {
            m28195a.m28207a(c8271c.m28138d()).mo28212b(c8271c.m28137c());
        } else {
            m28195a.m28207a(c8271c.m28137c()).mo28212b(c8271c.m28138d());
        }
        if (view.getBackground() == null) {
            view.setBackground(m28195a.m28211a());
        }
    }

    /* renamed from: b */
    private void m28260b() {
        C8288a.m28231a().m28234b();
        C8291b c8291b = this.f23461b;
        if (c8291b != null) {
            c8291b.m28244b();
            this.f23461b = null;
        }
        C8269a.m28130a().f23366a = null;
        if (this.f23460a != null) {
            this.f23460a = null;
        }
        Map<String, Bitmap> map = this.f23462c;
        if (map != null) {
            if (map.entrySet() != null) {
                try {
                    Iterator<Map.Entry<String, Bitmap>> it = this.f23462c.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<String, Bitmap> next = it.next();
                        if (next != null && next.getValue() != null && !next.getValue().isRecycled()) {
                            next.getValue().recycle();
                        }
                        it.remove();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            this.f23462c.clear();
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m28254a(C8292a c8292a, Map map, List list, int i2) {
        if (map == null || list == null || list.size() <= 1) {
            return;
        }
        if (map.containsKey("choice_one_callback") && (map.get("choice_one_callback") instanceof InterfaceC8277d)) {
            InterfaceC8277d interfaceC8277d = (InterfaceC8277d) map.get("choice_one_callback");
            if (interfaceC8277d != null) {
                interfaceC8277d.mo27544a((CampaignEx) list.get(i2));
                try {
                    CampaignEx campaignEx = (CampaignEx) list.get(i2);
                    HashMap hashMap = new HashMap();
                    hashMap.put(CampaignEx.JSON_NATIVE_VIDEO_CLICK, "0");
                    hashMap.put("time", c8292a.f23468i + "");
                    hashMap.put("choose_cid", campaignEx.getId());
                    hashMap.put(C7198a.h.f17569L, i2 + "");
                    hashMap.put("type", "choseFromTwoSelect");
                    C8391a.m28483a("2000103", campaignEx, hashMap);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
            }
            c8292a.m28260b();
            return;
        }
        if (map.containsKey("order_view_callback") && (map.get("order_view_callback") instanceof InterfaceC8276c)) {
            InterfaceC8276c interfaceC8276c = (InterfaceC8276c) map.get("order_view_callback");
            if (interfaceC8276c != null) {
                interfaceC8276c.mo28184a((CampaignEx) list.get(i2), i2);
            }
            c8292a.m28260b();
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m28253a(C8292a c8292a, Map map) {
        if (map != null) {
            try {
                if (map.containsKey("order_view_callback") && (map.get("order_view_callback") instanceof InterfaceC8276c)) {
                    ((InterfaceC8276c) map.get("order_view_callback")).mo28183a();
                    c8292a.m28260b();
                }
            } catch (Exception e2) {
                C7712aa.m26198d("DataEnergizeWrapper", e2.getMessage());
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m28252a(C8292a c8292a, C8271c c8271c, View view) {
        Map<String, Bitmap> map = c8292a.f23462c;
        if (map == null || map.size() <= 1) {
            return;
        }
        new C8286b();
        Map<String, Bitmap> map2 = c8292a.f23462c;
        if (view != null) {
            C8288a.m28231a().m28233a(map2, c8271c, view);
        }
    }

    /* renamed from: b */
    static /* synthetic */ void m28261b(C8292a c8292a, Map map) {
        if (map != null) {
            try {
                if (map.containsKey("choice_one_callback") && (map.get("choice_one_callback") instanceof InterfaceC8277d)) {
                    ((InterfaceC8277d) map.get("choice_one_callback")).mo27543a();
                    c8292a.m28260b();
                }
            } catch (Exception e2) {
                C7712aa.m26198d("DataEnergizeWrapper", e2.getMessage());
            }
        }
    }
}
