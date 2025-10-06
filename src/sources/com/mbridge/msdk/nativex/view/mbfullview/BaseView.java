package com.mbridge.msdk.nativex.view.mbfullview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* loaded from: classes3.dex */
public class BaseView extends RelativeLayout {

    /* renamed from: a */
    protected RelativeLayout f22110a;

    /* renamed from: b */
    protected RelativeLayout f22111b;

    /* renamed from: c */
    protected RelativeLayout f22112c;

    /* renamed from: d */
    protected ImageView f22113d;

    /* renamed from: e */
    protected TextView f22114e;

    /* renamed from: f */
    protected ProgressBar f22115f;

    /* renamed from: g */
    protected FrameLayout f22116g;

    /* renamed from: h */
    protected LinearLayout f22117h;

    /* renamed from: i */
    protected RelativeLayout f22118i;
    public EnumC7927a style;

    /* renamed from: com.mbridge.msdk.nativex.view.mbfullview.BaseView$a */
    public enum EnumC7927a {
        FULL_TOP_VIEW,
        FULL_MIDDLE_VIEW
    }

    public FrameLayout getmAnimationContent() {
        return this.f22116g;
    }

    public LinearLayout getmAnimationPlayer() {
        return this.f22117h;
    }

    public BaseView(Context context) {
        super(context);
        View inflate = LayoutInflater.from(getContext()).inflate(C7745t.m26412a(getContext(), "mbridge_nativex_fullbasescreen", TtmlNode.TAG_LAYOUT), this);
        this.f22118i = (RelativeLayout) inflate;
        if (inflate != null) {
            this.f22110a = (RelativeLayout) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_full_rl_playcontainer", "id"));
            this.f22111b = (RelativeLayout) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_full_player_parent", "id"));
            this.f22112c = (RelativeLayout) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_full_rl_close", "id"));
            this.f22113d = (ImageView) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_full_iv_close", "id"));
            this.f22114e = (TextView) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_full_tv_install", "id"));
            this.f22115f = (ProgressBar) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_full_pb_loading", "id"));
            this.f22116g = (FrameLayout) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_full_animation_content", "id"));
            this.f22117h = (LinearLayout) inflate.findViewById(C7745t.m26412a(getContext(), "mbridge_full_animation_player", "id"));
            inflate.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
    }

    public RelativeLayout getMBridgeFullPlayContainer() {
        return this.f22110a;
    }

    public RelativeLayout getMBridgeFullPlayerParent() {
        return this.f22111b;
    }

    public RelativeLayout getMBridgeFullClose() {
        return this.f22112c;
    }

    public ImageView getMBridgeFullIvClose() {
        return this.f22113d;
    }

    public TextView getMBridgeFullTvInstall() {
        return this.f22114e;
    }

    public ProgressBar getMBridgeFullPb() {
        return this.f22115f;
    }

    public EnumC7927a getStytle() {
        return this.style;
    }

    public void setStytle(EnumC7927a enumC7927a) {
        this.style = enumC7927a;
    }
}
