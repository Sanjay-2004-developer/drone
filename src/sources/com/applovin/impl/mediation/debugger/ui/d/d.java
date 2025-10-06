package com.applovin.impl.mediation.debugger.ui.d;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.impl.sdk.utils.g;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class d extends BaseAdapter implements View.OnClickListener {
    protected Context E;
    private List<c> asJ = new ArrayList();
    private Map<Integer, Integer> asK = new HashMap();
    private a asL;

    public interface a {
        void onClick(com.applovin.impl.mediation.debugger.ui.d.a aVar, c cVar);
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    protected abstract int gg(int i2);

    protected abstract c gh(int i2);

    protected abstract List<c> gi(int i2);

    protected abstract int tM();

    protected c xa() {
        return null;
    }

    protected d(Context context) {
        this.E = context.getApplicationContext();
    }

    public void a(a aVar) {
        this.asL = aVar;
    }

    public void wZ() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.mediation.debugger.ui.d.d$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                d.this.notifyDataSetChanged();
            }
        });
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i2) {
        return getItem(i2).isEnabled();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return c.getViewTypeCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i2) {
        return getItem(i2).wS();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.asJ.size();
    }

    @Override // android.widget.Adapter
    /* renamed from: go, reason: merged with bridge method [inline-methods] */
    public c getItem(int i2) {
        return this.asJ.get(i2);
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        int i2;
        this.asJ = new ArrayList();
        int tM = tM();
        this.asK = new HashMap(tM);
        c xa = xa();
        if (xa != null) {
            this.asJ.add(xa);
            i2 = 1;
        } else {
            i2 = 0;
        }
        for (int i3 = 0; i3 < tM; i3++) {
            int gg = gg(i3);
            if (gg != 0) {
                this.asJ.add(gh(i3));
                this.asJ.addAll(gi(i3));
                this.asK.put(Integer.valueOf(i3), Integer.valueOf(i2));
                i2 += gg + 1;
            }
        }
        this.asJ.add(new e(""));
        super.notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        b bVar;
        c item = getItem(i2);
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(item.wT(), viewGroup, false);
            bVar = new b();
            bVar.asq = (TextView) view.findViewById(R.id.text1);
            bVar.asr = (TextView) view.findViewById(R.id.text2);
            bVar.imageView = (ImageView) view.findViewById(com.applovin.sdk.R.id.imageView);
            bVar.ass = (ImageView) view.findViewById(com.applovin.sdk.R.id.detailImageView);
            view.setTag(bVar);
            view.setOnClickListener(this);
            view.setBackground(q(view));
        } else {
            bVar = (b) view.getTag();
        }
        bVar.fx(i2);
        bVar.a(item);
        view.setEnabled(item.isEnabled());
        return view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar = (b) view.getTag();
        c wR = bVar.wR();
        com.applovin.impl.mediation.debugger.ui.d.a gp = gp(bVar.il());
        a aVar = this.asL;
        if (aVar == null || gp == null) {
            return;
        }
        aVar.onClick(gp, wR);
    }

    private com.applovin.impl.mediation.debugger.ui.d.a gp(int i2) {
        for (int i3 = 0; i3 < tM(); i3++) {
            Integer num = this.asK.get(Integer.valueOf(i3));
            if (num != null) {
                if (i2 <= num.intValue() + gg(i3)) {
                    return new com.applovin.impl.mediation.debugger.ui.d.a(i3, i2 - (num.intValue() + 1));
                }
            }
        }
        return null;
    }

    private Drawable q(View view) {
        Drawable background = view.getBackground();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(g.a(com.applovin.sdk.R.color.applovin_sdk_highlightListItemColor, this.E));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable);
        stateListDrawable.addState(new int[0], background);
        return stateListDrawable;
    }
}
