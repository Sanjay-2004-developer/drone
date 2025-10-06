package com.mbridge.msdk.nativex.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.mbridge.msdk.nativex.view.MBNativeRollView;
import com.mbridge.msdk.out.Frame;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class RollingAdapter extends PagerAdapter {
    private List<Frame> list;
    private List<View> listview = new ArrayList();
    private MBNativeRollView.InterfaceC7917a mvinterface;

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public MBNativeRollView.InterfaceC7917a getMvinterface() {
        return this.mvinterface;
    }

    public void setMvinterface(MBNativeRollView.InterfaceC7917a interfaceC7917a) {
        this.mvinterface = interfaceC7917a;
    }

    public RollingAdapter(List<Frame> list) {
        this.list = new ArrayList();
        this.list = list;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.list.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i2) {
        List<Frame> list;
        View m27203a;
        if (this.mvinterface == null || (list = this.list) == null || list.size() <= 0 || (m27203a = this.mvinterface.m27203a(this.list.get(i2), i2)) == null) {
            return null;
        }
        this.listview.add(m27203a);
        viewGroup.addView(m27203a);
        return m27203a;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i2, Object obj) {
        viewGroup.removeView(this.listview.get(i2));
    }
}
