package sg.bigo.ads.p447ad.splash;

import android.animation.Animator;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import sg.bigo.ads.C8922R;
import sg.bigo.ads.api.p454a.InterfaceC9000j;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.utils.C9116a;
import sg.bigo.ads.common.utils.C9117b;
import sg.bigo.ads.common.utils.C9120e;

/* renamed from: sg.bigo.ads.ad.splash.a */
/* loaded from: classes4.dex */
final class C8981a {
    /* renamed from: a */
    static int m29941a(InterfaceC9000j interfaceC9000j) {
        int mo30028a = interfaceC9000j.mo30028a("splash_orientation");
        int mo30028a2 = interfaceC9000j.mo30028a("splash_style");
        int i2 = C8922R.layout.bigo_ad_splash_style_fullscreen;
        return (mo30028a == 0 && mo30028a2 == 1) ? C8922R.layout.bigo_ad_splash_style_halfscreen : i2;
    }

    /* renamed from: a */
    static void m29942a(ViewGroup viewGroup) {
        View m30692a = C9116a.m30692a(viewGroup.getContext(), C8922R.layout.bigo_ad_splash_item_ripple, viewGroup, false);
        if (m30692a != null) {
            viewGroup.addView(m30692a);
            Interpolator m30705a = C9117b.m30705a(2);
            ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(m30692a, PropertyValuesHolder.ofFloat("alpha", 0.0f, 0.2f, 0.2f, 0.0f), PropertyValuesHolder.ofFloat("scaleX", 0.0f, 1.0f, 2.5f, 4.5f), PropertyValuesHolder.ofFloat("scaleY", 0.0f, 1.0f, 2.5f, 4.5f));
            ofPropertyValuesHolder.setDuration(1000L);
            ofPropertyValuesHolder.setInterpolator(m30705a);
            ofPropertyValuesHolder.setRepeatCount(-1);
            ofPropertyValuesHolder.start();
        }
    }

    /* renamed from: a */
    static void m29943a(final ViewGroup viewGroup, final int i2) {
        final View findViewById = viewGroup.findViewById(C8922R.id.splash_btn_cta);
        if (findViewById == null) {
            return;
        }
        findViewById.setAlpha(0.0f);
        viewGroup.post(new Runnable() { // from class: sg.bigo.ads.ad.splash.a.1
            @Override // java.lang.Runnable
            public final void run() {
                View view = findViewById;
                C9117b.b bVar = new C9117b.b() { // from class: sg.bigo.ads.ad.splash.a.1.1
                    @Override // sg.bigo.ads.common.utils.C9117b.b, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        final ViewGroup viewGroup2 = viewGroup;
                        int i3 = i2;
                        if (i3 == 1 || i3 == 2 || i3 == 3) {
                            viewGroup2 = (ViewGroup) viewGroup2.findViewById(C8922R.id.splash_cta_inner);
                            viewGroup2.setVisibility(0);
                        }
                        if (i3 == 0) {
                            View m30692a = C9116a.m30692a(viewGroup2.getContext(), C8922R.layout.bigo_ad_splash_item_cta_bg, viewGroup2, false);
                            if (m30692a != null) {
                                viewGroup2.addView(m30692a);
                                ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(m30692a, PropertyValuesHolder.ofKeyframe("alpha", Keyframe.ofFloat(0.0f, 0.3f), Keyframe.ofFloat(0.8f, 0.0f)), PropertyValuesHolder.ofKeyframe("scaleX", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.8f, 1.07f)), PropertyValuesHolder.ofKeyframe("scaleY", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.8f, 1.54f)));
                                ofPropertyValuesHolder.setDuration(1000L);
                                ofPropertyValuesHolder.setInterpolator(C9117b.m30705a(2));
                                ofPropertyValuesHolder.setRepeatCount(-1);
                                ofPropertyValuesHolder.start();
                                return;
                            }
                            return;
                        }
                        if (i3 == 1) {
                            View m30692a2 = C9116a.m30692a(viewGroup2.getContext(), C8922R.layout.bigo_ad_splash_item_arrow, viewGroup2, false);
                            if (m30692a2 != null) {
                                viewGroup2.addView(m30692a2);
                                float m30723a = C9120e.m30723a(C9025a.f26104a, 6);
                                ObjectAnimator ofPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(m30692a2, PropertyValuesHolder.ofKeyframe("translationX", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.24f, -m30723a), Keyframe.ofFloat(0.44f, m30723a), Keyframe.ofFloat(0.64f, 0.0f)));
                                ofPropertyValuesHolder2.setDuration(1000L);
                                ofPropertyValuesHolder2.setRepeatCount(-1);
                                ofPropertyValuesHolder2.start();
                                return;
                            }
                            return;
                        }
                        if (i3 == 2) {
                            C8981a.m29942a(viewGroup2);
                            viewGroup2.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.splash.a.2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C8981a.m29942a(viewGroup2);
                                }
                            }, 150L);
                            return;
                        }
                        if (i3 == 3) {
                            View m30692a3 = C9116a.m30692a(viewGroup2.getContext(), C8922R.layout.bigo_ad_splash_item_flash, viewGroup2, false);
                            if (m30692a3 != null) {
                                viewGroup2.addView(m30692a3);
                                ObjectAnimator ofPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder(m30692a3, PropertyValuesHolder.ofKeyframe("translationX", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.72f, viewGroup2.getWidth())));
                                ofPropertyValuesHolder3.setDuration(1000L);
                                ofPropertyValuesHolder3.setRepeatCount(-1);
                                ofPropertyValuesHolder3.start();
                                return;
                            }
                            return;
                        }
                        if (i3 != 4) {
                            if (i3 != 5) {
                                return;
                            }
                            C9116a.m30692a(viewGroup2.getContext(), C8922R.layout.bigo_ad_splash_item_slide, viewGroup2, viewGroup2 != null);
                            View findViewById2 = viewGroup2.findViewById(C8922R.id.splash_slide);
                            if (findViewById2 != null) {
                                float m30723a2 = C9120e.m30723a(C9025a.f26104a, 10);
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(findViewById2, "translationY", 0.0f, m30723a2, m30723a2 * (-2.0f), 0.0f, 0.0f);
                                ofFloat.setDuration(1000L);
                                ofFloat.setRepeatCount(-1);
                                ofFloat.start();
                                return;
                            }
                            return;
                        }
                        View m30692a4 = C9116a.m30692a(viewGroup2.getContext(), C8922R.layout.bigo_ad_splash_item_click_guide, viewGroup2, false);
                        if (m30692a4 != null) {
                            viewGroup2.addView(m30692a4);
                            final View findViewById3 = m30692a4.findViewById(C8922R.id.click_gesture);
                            final View findViewById4 = m30692a4.findViewById(C8922R.id.click_ripple);
                            final RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 10.0f, 1, 0.5f, 1, 0.6f);
                            rotateAnimation.setDuration(200L);
                            rotateAnimation.setStartOffset(560L);
                            rotateAnimation.setFillAfter(true);
                            final RotateAnimation rotateAnimation2 = new RotateAnimation(10.0f, 0.0f, 1, 0.5f, 1, 0.6f);
                            rotateAnimation2.setDuration(240L);
                            rotateAnimation2.setFillAfter(true);
                            final AnimationSet animationSet = new AnimationSet(false);
                            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 5.0f, 1.0f, 5.0f, 1, 0.5f, 1, 0.5f);
                            scaleAnimation.setDuration(400L);
                            scaleAnimation.setInterpolator(C9117b.m30705a(2));
                            scaleAnimation.setFillAfter(true);
                            animationSet.addAnimation(scaleAnimation);
                            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                            alphaAnimation.setDuration(400L);
                            scaleAnimation.setInterpolator(C9117b.m30705a(2));
                            alphaAnimation.setFillAfter(true);
                            animationSet.addAnimation(alphaAnimation);
                            alphaAnimation.setAnimationListener(new C9117b.a() { // from class: sg.bigo.ads.ad.splash.a.3
                                @Override // sg.bigo.ads.common.utils.C9117b.a, android.view.animation.Animation.AnimationListener
                                public final void onAnimationEnd(Animation animation) {
                                    findViewById4.setVisibility(4);
                                }
                            });
                            rotateAnimation.setAnimationListener(new C9117b.a() { // from class: sg.bigo.ads.ad.splash.a.4
                                @Override // sg.bigo.ads.common.utils.C9117b.a, android.view.animation.Animation.AnimationListener
                                public final void onAnimationEnd(Animation animation) {
                                    findViewById3.startAnimation(rotateAnimation2);
                                }
                            });
                            rotateAnimation2.setAnimationListener(new C9117b.a() { // from class: sg.bigo.ads.ad.splash.a.5
                                @Override // sg.bigo.ads.common.utils.C9117b.a, android.view.animation.Animation.AnimationListener
                                public final void onAnimationEnd(Animation animation) {
                                    findViewById3.startAnimation(rotateAnimation);
                                    findViewById4.setVisibility(0);
                                    findViewById4.startAnimation(animationSet);
                                }
                            });
                            findViewById3.startAnimation(rotateAnimation);
                        }
                    }
                };
                ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f), PropertyValuesHolder.ofFloat("translationY", view.getHeight() * 0.6f, 0.0f));
                ofPropertyValuesHolder.setDuration(400L);
                ofPropertyValuesHolder.addListener(bVar);
                ofPropertyValuesHolder.start();
            }
        });
    }

    /* renamed from: b */
    static boolean m29944b(InterfaceC9000j interfaceC9000j) {
        return interfaceC9000j.mo30028a("splash_orientation") == 1;
    }
}
