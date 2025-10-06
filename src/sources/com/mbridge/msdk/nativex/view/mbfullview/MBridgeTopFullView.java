package com.mbridge.msdk.nativex.view.mbfullview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* loaded from: classes3.dex */
public class MBridgeTopFullView extends BaseView {
    public static final String INTERFACE_RESULT = MBridgeTopFullView.class.getName() + "WithResault";

    /* renamed from: j */
    protected ImageView f22122j;

    /* renamed from: k */
    protected TextView f22123k;

    /* renamed from: l */
    protected TextView f22124l;

    /* renamed from: m */
    protected StarLevelLayoutView f22125m;

    public ImageView getMBridgeFullViewDisplayIcon() {
        return this.f22122j;
    }

    public TextView getMBridgeFullViewDisplayTitle() {
        return this.f22123k;
    }

    public TextView getMBridgeFullViewDisplayDscription() {
        return this.f22124l;
    }

    public StarLevelLayoutView getStarLevelLayoutView() {
        return this.f22125m;
    }

    public MBridgeTopFullView(Context context) {
        super(context);
        View inflate = LayoutInflater.from(getContext()).inflate(C7745t.m26412a(getContext(), "mbridge_nativex_fullscreen_top", TtmlNode.TAG_LAYOUT), this.f22118i);
        if (inflate != null) {
            this.f22122j = (ImageView) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_full_tv_display_icon", "id"));
            this.f22123k = (TextView) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_full_tv_display_title", "id"));
            this.f22124l = (TextView) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_full_tv_display_description", "id"));
            this.f22125m = (StarLevelLayoutView) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_full_tv_feeds_star", "id"));
            this.f22124l.setTextColor(-7829368);
            inflate.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            updateLayoutParams();
        }
    }

    public void updateLayoutParams() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(10);
        this.f22110a.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(10);
        this.f22111b.setLayoutParams(layoutParams2);
    }
}
