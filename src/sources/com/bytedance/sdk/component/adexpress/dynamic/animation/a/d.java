package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: BaseAnimation.java */
/* loaded from: classes2.dex */
public abstract class d implements com.bytedance.sdk.component.adexpress.dynamic.dynamicview.e {

    /* renamed from: b, reason: collision with root package name */
    com.bytedance.sdk.component.adexpress.dynamic.b.a f2592b;

    /* renamed from: c, reason: collision with root package name */
    public View f2593c;

    /* renamed from: d, reason: collision with root package name */
    private Set<ScheduledFuture<?>> f2594d = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public List<ObjectAnimator> f2591a = a();

    abstract List<ObjectAnimator> a();

    public d(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a aVar) {
        this.f2593c = view;
        this.f2592b = aVar;
    }

    public void c() {
        List<ObjectAnimator> list = this.f2591a;
        if (list == null) {
            return;
        }
        for (final ObjectAnimator objectAnimator : list) {
            objectAnimator.start();
            if (this.f2592b.q() > 0.0d) {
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
                        a aVar = d.this.new a(objectAnimator);
                        ScheduledFuture<?> schedule = com.bytedance.sdk.component.g.f.f().schedule(aVar, (long) (d.this.f2592b.q() * 1000.0d), TimeUnit.MILLISECONDS);
                        aVar.a(schedule);
                        d.this.f2594d.add(schedule);
                    }
                });
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.e
    public void b() {
        List<ObjectAnimator> list = this.f2591a;
        if (list == null) {
            return;
        }
        for (ObjectAnimator objectAnimator : list) {
            objectAnimator.cancel();
            objectAnimator.removeAllUpdateListeners();
        }
        Iterator<ScheduledFuture<?>> it = this.f2594d.iterator();
        while (it.hasNext()) {
            it.next().cancel(true);
        }
    }

    ObjectAnimator a(final ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay((long) (this.f2592b.n() * 1000.0d));
        if (this.f2592b.o() > 0) {
            objectAnimator.setRepeatCount(this.f2592b.o() - 1);
        } else {
            objectAnimator.setRepeatCount(-1);
        }
        if (!"normal".equals(this.f2592b.p())) {
            if ("alternate".equals(this.f2592b.p()) || "alternate-reverse".equals(this.f2592b.p())) {
                objectAnimator.setRepeatMode(2);
            } else {
                objectAnimator.setRepeatMode(1);
            }
        }
        if ("ease-in-out".equals(this.f2592b.m())) {
            objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        } else if ("ease-in".equals(this.f2592b.p())) {
            objectAnimator.setInterpolator(new AccelerateInterpolator());
        } else if ("ease-out".equals(this.f2592b.p())) {
            objectAnimator.setInterpolator(new DecelerateInterpolator());
        } else {
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.a.d.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (valueAnimator.getCurrentPlayTime() > 0) {
                    d.this.f2593c.setVisibility(0);
                    if (d.this.f2593c.getParent() instanceof DynamicBaseWidgetImp) {
                        ((View) d.this.f2593c.getParent()).setVisibility(0);
                    }
                    objectAnimator.removeAllUpdateListeners();
                }
            }
        });
        return objectAnimator;
    }

    /* compiled from: BaseAnimation.java */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        ObjectAnimator f2599a;

        /* renamed from: b, reason: collision with root package name */
        ScheduledFuture<?> f2600b;

        a(ObjectAnimator objectAnimator) {
            this.f2599a = objectAnimator;
        }

        public void a(ScheduledFuture<?> scheduledFuture) {
            this.f2600b = scheduledFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.component.adexpress.a.a.a.a().c() != null) {
                com.bytedance.sdk.component.adexpress.a.a.a.a().c().c().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.a.d.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.f2599a.resume();
                    }
                });
                if (this.f2600b != null) {
                    d.this.f2594d.remove(this.f2600b);
                }
            }
        }
    }
}
