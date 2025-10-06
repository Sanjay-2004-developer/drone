package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.mbridge.msdk.foundation.tools.C7745t;

/* loaded from: classes3.dex */
public class SoundImageView extends ImageView {

    /* renamed from: a */
    private boolean f19609a;

    public SoundImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19609a = true;
    }

    public SoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19609a = true;
    }

    public SoundImageView(Context context) {
        super(context);
        this.f19609a = true;
    }

    public boolean getStatus() {
        return this.f19609a;
    }

    public void setSoundStatus(boolean z) {
        this.f19609a = z;
        if (z) {
            setImageResource(C7745t.m26412a(getContext(), "mbridge_reward_sound_open", "drawable"));
        } else {
            setImageResource(C7745t.m26412a(getContext(), "mbridge_reward_sound_close", "drawable"));
        }
    }
}
