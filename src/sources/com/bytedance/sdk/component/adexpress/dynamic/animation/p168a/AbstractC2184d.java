package com.bytedance.sdk.component.adexpress.dynamic.animation.p168a;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2248e;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2199a;
import com.bytedance.sdk.component.adexpress.p160a.p161a.C2135a;
import com.bytedance.sdk.component.p211g.C2511f;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: BaseAnimation.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.a.d */
/* loaded from: classes2.dex */
public abstract class AbstractC2184d implements InterfaceC2248e {

    /* renamed from: b */
    C2199a f7142b;

    /* renamed from: c */
    public View f7143c;

    /* renamed from: d */
    private Set<ScheduledFuture<?>> f7144d = new HashSet();

    /* renamed from: a */
    public List<ObjectAnimator> f7141a = mo11633a();

    /* renamed from: a */
    abstract List<ObjectAnimator> mo11633a();

    public AbstractC2184d(View view, C2199a c2199a) {
        this.f7143c = view;
        this.f7142b = c2199a;
    }

    /* renamed from: c */
    public void m11640c() {
        List<ObjectAnimator> list = this.f7141a;
        if (list == null) {
            return;
        }
        for (final ObjectAnimator objectAnimator : list) {
            objectAnimator.start();
            if (this.f7142b.m11684q() > 0.0d) {
                objectAnimator.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.a.d.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator, boolean z) {
                        onAnimationStart(animator);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator, boolean z) {
                        onAnimationEnd(animator);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                        objectAnimator.pause();
                        a aVar = AbstractC2184d.this.new a(objectAnimator);
                        ScheduledFuture<?> schedule = C2511f.m13411f().schedule(aVar, (long) (AbstractC2184d.this.f7142b.m11684q() * 1000.0d), TimeUnit.MILLISECONDS);
                        aVar.m11641a(schedule);
                        AbstractC2184d.this.f7144d.add(schedule);
                    }
                });
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2248e
    /* renamed from: b */
    public void mo11635b() {
        List<ObjectAnimator> list = this.f7141a;
        if (list == null) {
            return;
        }
        for (ObjectAnimator objectAnimator : list) {
            objectAnimator.cancel();
            objectAnimator.removeAllUpdateListeners();
        }
        Iterator<ScheduledFuture<?>> it = this.f7144d.iterator();
        while (it.hasNext()) {
            it.next().cancel(true);
        }
    }

    /* renamed from: a */
    ObjectAnimator m11639a(final ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay((long) (this.f7142b.m11681n() * 1000.0d));
        if (this.f7142b.m11682o() > 0) {
            objectAnimator.setRepeatCount(this.f7142b.m11682o() - 1);
        } else {
            objectAnimator.setRepeatCount(-1);
        }
        if (!"normal".equals(this.f7142b.m11683p())) {
            if ("alternate".equals(this.f7142b.m11683p()) || "alternate-reverse".equals(this.f7142b.m11683p())) {
                objectAnimator.setRepeatMode(2);
            } else {
                objectAnimator.setRepeatMode(1);
            }
        }
        if ("ease-in-out".equals(this.f7142b.m11680m())) {
            objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        } else if ("ease-in".equals(this.f7142b.m11683p())) {
            objectAnimator.setInterpolator(new AccelerateInterpolator());
        } else if ("ease-out".equals(this.f7142b.m11683p())) {
            objectAnimator.setInterpolator(new DecelerateInterpolator());
        } else {
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.a.d.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (valueAnimator.getCurrentPlayTime() > 0) {
                    AbstractC2184d.this.f7143c.setVisibility(0);
                    if (AbstractC2184d.this.f7143c.getParent() instanceof DynamicBaseWidgetImp) {
                        ((View) AbstractC2184d.this.f7143c.getParent()).setVisibility(0);
                    }
                    objectAnimator.removeAllUpdateListeners();
                }
            }
        });
        return objectAnimator;
    }

    /* compiled from: BaseAnimation.java */
    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.a.d$a */
    public class a implements Runnable {

        /* renamed from: a */
        ObjectAnimator f7149a;

        /* renamed from: b */
        ScheduledFuture<?> f7150b;

        a(ObjectAnimator objectAnimator) {
            this.f7149a = objectAnimator;
        }

        /* renamed from: a */
        public void m11641a(ScheduledFuture<?> scheduledFuture) {
            this.f7150b = scheduledFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2135a.m11206a().m11212c() != null) {
                C2135a.m11206a().m11212c().mo11221c().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.a.d.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.f7149a.resume();
                    }
                });
                if (this.f7150b != null) {
                    AbstractC2184d.this.f7144d.remove(this.f7150b);
                }
            }
        }
    }
}
