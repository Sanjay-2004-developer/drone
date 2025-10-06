package com.facebook.ads.internal.checkerframework.checker.nullness.qual;

import com.facebook.ads.internal.checkerframework.framework.qual.DefaultFor;
import com.facebook.ads.internal.checkerframework.framework.qual.DefaultInUncheckedCodeFor;
import com.facebook.ads.internal.checkerframework.framework.qual.DefaultQualifierInHierarchy;
import com.facebook.ads.internal.checkerframework.framework.qual.QualifierForLiterals;
import com.facebook.ads.internal.checkerframework.framework.qual.SubtypeOf;
import com.facebook.ads.internal.checkerframework.framework.qual.UpperBoundFor;
import com.facebook.ads.redexgen.p284X.EnumC373777;
import com.facebook.ads.redexgen.p284X.EnumC37477L;
import com.facebook.ads.redexgen.p284X.EnumC37487M;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@SubtypeOf({MonotonicNonNull.class})
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@UpperBoundFor(typeKinds = {EnumC37477L.A0I, EnumC37477L.A0C, EnumC37477L.A04, EnumC37477L.A06, EnumC37477L.A08, EnumC37477L.A0B, EnumC37477L.A0E, EnumC37477L.A0J, EnumC37477L.A05})
@Retention(RetentionPolicy.RUNTIME)
@QualifierForLiterals({EnumC373777.A0B})
@DefaultFor({EnumC37487M.A05})
@DefaultQualifierInHierarchy
@DefaultInUncheckedCodeFor({EnumC37487M.A0E, EnumC37487M.A0C})
@Documented
/* loaded from: assets/audience_network.dex */
public @interface NonNull {
}
