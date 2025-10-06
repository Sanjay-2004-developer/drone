package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.google.android.material.C5632R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public final class SlideDistanceProvider implements VisibilityAnimatorProvider {
    private static final int DEFAULT_DISTANCE = -1;
    private int slideDistance = -1;
    private int slideEdge;

    @Retention(RetentionPolicy.SOURCE)
    public @interface GravityFlag {
    }

    public SlideDistanceProvider(int i2) {
        this.slideEdge = i2;
    }

    public int getSlideEdge() {
        return this.slideEdge;
    }

    public void setSlideEdge(int i2) {
        this.slideEdge = i2;
    }

    public int getSlideDistance() {
        return this.slideDistance;
    }

    public void setSlideDistance(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("Slide distance must be positive. If attempting to reverse the direction of the slide, use setSlideEdge(int) instead.");
        }
        this.slideDistance = i2;
    }

    @Override // com.google.android.material.transition.platform.VisibilityAnimatorProvider
    public Animator createAppear(ViewGroup viewGroup, View view) {
        return createTranslationAppearAnimator(viewGroup, view, this.slideEdge, getSlideDistanceOrDefault(view.getContext()));
    }

    @Override // com.google.android.material.transition.platform.VisibilityAnimatorProvider
    public Animator createDisappear(ViewGroup viewGroup, View view) {
        return createTranslationDisappearAnimator(viewGroup, view, this.slideEdge, getSlideDistanceOrDefault(view.getContext()));
    }

    private int getSlideDistanceOrDefault(Context context) {
        int i2 = this.slideDistance;
        return i2 != -1 ? i2 : context.getResources().getDimensionPixelSize(C5632R.dimen.mtrl_transition_shared_axis_slide_distance);
    }

    private static Animator createTranslationAppearAnimator(View view, View view2, int i2, int i3) {
        if (i2 == 3) {
            return createTranslationXAnimator(view2, i3, 0.0f);
        }
        if (i2 == 5) {
            return createTranslationXAnimator(view2, -i3, 0.0f);
        }
        if (i2 == 48) {
            return createTranslationYAnimator(view2, -i3, 0.0f);
        }
        if (i2 == 80) {
            return createTranslationYAnimator(view2, i3, 0.0f);
        }
        if (i2 == 8388611) {
            return createTranslationXAnimator(view2, isRtl(view) ? i3 : -i3, 0.0f);
        }
        if (i2 == 8388613) {
            return createTranslationXAnimator(view2, isRtl(view) ? -i3 : i3, 0.0f);
        }
        throw new IllegalArgumentException("Invalid slide direction: " + i2);
    }

    private static Animator createTranslationDisappearAnimator(View view, View view2, int i2, int i3) {
        if (i2 == 3) {
            return createTranslationXAnimator(view2, 0.0f, -i3);
        }
        if (i2 == 5) {
            return createTranslationXAnimator(view2, 0.0f, i3);
        }
        if (i2 == 48) {
            return createTranslationYAnimator(view2, 0.0f, i3);
        }
        if (i2 == 80) {
            return createTranslationYAnimator(view2, 0.0f, -i3);
        }
        if (i2 == 8388611) {
            return createTranslationXAnimator(view2, 0.0f, isRtl(view) ? -i3 : i3);
        }
        if (i2 == 8388613) {
            return createTranslationXAnimator(view2, 0.0f, isRtl(view) ? i3 : -i3);
        }
        throw new IllegalArgumentException("Invalid slide direction: " + i2);
    }

    private static Animator createTranslationXAnimator(View view, float f2, float f3) {
        return ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f2, f3));
    }

    private static Animator createTranslationYAnimator(View view, float f2, float f3) {
        return ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f2, f3));
    }

    private static boolean isRtl(View view) {
        return ViewCompat.getLayoutDirection(view) == 1;
    }
}
