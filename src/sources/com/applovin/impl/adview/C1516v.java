package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: com.applovin.impl.adview.v */
/* loaded from: classes.dex */
public class C1516v extends View {
    private final C1510p ain;
    private boolean aio;

    /* renamed from: com.applovin.impl.adview.v$a */
    interface a {
        void onFailure();

        /* renamed from: rj */
        void mo6982rj();
    }

    /* renamed from: sh */
    public boolean m7092sh() {
        return this.aio;
    }

    public C1516v(C1510p c1510p, Context context) {
        super(context);
        this.ain = c1510p;
        setClickable(false);
        setFocusable(false);
    }

    /* renamed from: sg */
    public void m7091sg() {
        m7090a(null);
    }

    /* renamed from: a */
    public void m7090a(a aVar) {
        if (this.aio) {
            if (aVar != null) {
                aVar.mo6982rj();
                return;
            }
            return;
        }
        Drawable m7049rM = this.ain.m7049rM();
        if (m7049rM == null) {
            if (aVar != null) {
                aVar.onFailure();
            }
        } else {
            setBackground(m7049rM);
            this.aio = true;
            if (aVar != null) {
                aVar.mo6982rj();
            }
        }
    }

    public String getIdentifier() {
        return this.ain.getIdentifier();
    }
}
