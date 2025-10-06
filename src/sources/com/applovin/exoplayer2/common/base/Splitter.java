package com.applovin.exoplayer2.common.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Splitter {
    private final int limit;
    private final boolean omitEmptyStrings;
    private final InterfaceC1057b strategy;
    private final CharMatcher trimmer;

    /* renamed from: com.applovin.exoplayer2.common.base.Splitter$b */
    private interface InterfaceC1057b {
        /* renamed from: b */
        Iterator<String> mo3623b(Splitter splitter, CharSequence charSequence);
    }

    private Splitter(InterfaceC1057b interfaceC1057b) {
        this(interfaceC1057b, false, CharMatcher.none(), Integer.MAX_VALUE);
    }

    private Splitter(InterfaceC1057b interfaceC1057b, boolean z, CharMatcher charMatcher, int i2) {
        this.strategy = interfaceC1057b;
        this.omitEmptyStrings = z;
        this.trimmer = charMatcher;
        this.limit = i2;
    }

    /* renamed from: on */
    public static Splitter m3619on(char c2) {
        return m3620on(CharMatcher.m3603is(c2));
    }

    /* renamed from: on */
    public static Splitter m3620on(final CharMatcher charMatcher) {
        Preconditions.checkNotNull(charMatcher);
        return new Splitter(new InterfaceC1057b() { // from class: com.applovin.exoplayer2.common.base.Splitter.1
            @Override // com.applovin.exoplayer2.common.base.Splitter.InterfaceC1057b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public AbstractC1056a mo3623b(Splitter splitter, CharSequence charSequence) {
                return new AbstractC1056a(splitter, charSequence) { // from class: com.applovin.exoplayer2.common.base.Splitter.1.1
                    @Override // com.applovin.exoplayer2.common.base.Splitter.AbstractC1056a
                    /* renamed from: aQ */
                    int mo3625aQ(int i2) {
                        return i2 + 1;
                    }

                    @Override // com.applovin.exoplayer2.common.base.Splitter.AbstractC1056a
                    /* renamed from: aP */
                    int mo3624aP(int i2) {
                        return CharMatcher.this.indexIn(this.f2593oT, i2);
                    }
                };
            }
        });
    }

    /* renamed from: on */
    public static Splitter m3621on(final String str) {
        Preconditions.checkArgument(str.length() != 0, "The separator may not be the empty string.");
        if (str.length() == 1) {
            return m3619on(str.charAt(0));
        }
        return new Splitter(new InterfaceC1057b() { // from class: com.applovin.exoplayer2.common.base.Splitter.2
            @Override // com.applovin.exoplayer2.common.base.Splitter.InterfaceC1057b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public AbstractC1056a mo3623b(Splitter splitter, CharSequence charSequence) {
                return new AbstractC1056a(splitter, charSequence) { // from class: com.applovin.exoplayer2.common.base.Splitter.2.1
                    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
                    
                        r6 = r6 + 1;
                     */
                    @Override // com.applovin.exoplayer2.common.base.Splitter.AbstractC1056a
                    /* renamed from: aP */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public int mo3624aP(int r6) {
                        /*
                            r5 = this;
                            com.applovin.exoplayer2.common.base.Splitter$2 r0 = com.applovin.exoplayer2.common.base.Splitter.C10542.this
                            java.lang.String r0 = r1
                            int r0 = r0.length()
                            java.lang.CharSequence r1 = r5.f2593oT
                            int r1 = r1.length()
                            int r1 = r1 - r0
                        Lf:
                            if (r6 > r1) goto L2d
                            r2 = 0
                        L12:
                            if (r2 >= r0) goto L2c
                            java.lang.CharSequence r3 = r5.f2593oT
                            int r4 = r2 + r6
                            char r3 = r3.charAt(r4)
                            com.applovin.exoplayer2.common.base.Splitter$2 r4 = com.applovin.exoplayer2.common.base.Splitter.C10542.this
                            java.lang.String r4 = r1
                            char r4 = r4.charAt(r2)
                            if (r3 == r4) goto L29
                            int r6 = r6 + 1
                            goto Lf
                        L29:
                            int r2 = r2 + 1
                            goto L12
                        L2c:
                            return r6
                        L2d:
                            r6 = -1
                            return r6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.common.base.Splitter.C10542.AnonymousClass1.mo3624aP(int):int");
                    }

                    @Override // com.applovin.exoplayer2.common.base.Splitter.AbstractC1056a
                    /* renamed from: aQ */
                    public int mo3625aQ(int i2) {
                        return i2 + str.length();
                    }
                };
            }
        });
    }

    public static Splitter fixedLength(final int i2) {
        Preconditions.checkArgument(i2 > 0, "The length may not be less than 1");
        return new Splitter(new InterfaceC1057b() { // from class: com.applovin.exoplayer2.common.base.Splitter.3
            @Override // com.applovin.exoplayer2.common.base.Splitter.InterfaceC1057b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public AbstractC1056a mo3623b(Splitter splitter, CharSequence charSequence) {
                return new AbstractC1056a(splitter, charSequence) { // from class: com.applovin.exoplayer2.common.base.Splitter.3.1
                    @Override // com.applovin.exoplayer2.common.base.Splitter.AbstractC1056a
                    /* renamed from: aQ */
                    public int mo3625aQ(int i3) {
                        return i3;
                    }

                    @Override // com.applovin.exoplayer2.common.base.Splitter.AbstractC1056a
                    /* renamed from: aP */
                    public int mo3624aP(int i3) {
                        int i4 = i3 + i2;
                        if (i4 < this.f2593oT.length()) {
                            return i4;
                        }
                        return -1;
                    }
                };
            }
        });
    }

    public Splitter omitEmptyStrings() {
        return new Splitter(this.strategy, true, this.trimmer, this.limit);
    }

    public Splitter limit(int i2) {
        Preconditions.checkArgument(i2 > 0, "must be greater than zero: %s", i2);
        return new Splitter(this.strategy, this.omitEmptyStrings, this.trimmer, i2);
    }

    public Splitter trimResults() {
        return trimResults(CharMatcher.whitespace());
    }

    public Splitter trimResults(CharMatcher charMatcher) {
        Preconditions.checkNotNull(charMatcher);
        return new Splitter(this.strategy, this.omitEmptyStrings, charMatcher, this.limit);
    }

    private Iterator<String> splittingIterator(CharSequence charSequence) {
        return this.strategy.mo3623b(this, charSequence);
    }

    public List<String> splitToList(CharSequence charSequence) {
        Preconditions.checkNotNull(charSequence);
        Iterator<String> splittingIterator = splittingIterator(charSequence);
        ArrayList arrayList = new ArrayList();
        while (splittingIterator.hasNext()) {
            arrayList.add(splittingIterator.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: com.applovin.exoplayer2.common.base.Splitter$a */
    private static abstract class AbstractC1056a extends AbstractC1060b<String> {
        int limit;

        /* renamed from: oT */
        final CharSequence f2593oT;

        /* renamed from: oU */
        int f2594oU = 0;
        final boolean omitEmptyStrings;
        final CharMatcher trimmer;

        /* renamed from: aP */
        abstract int mo3624aP(int i2);

        /* renamed from: aQ */
        abstract int mo3625aQ(int i2);

        protected AbstractC1056a(Splitter splitter, CharSequence charSequence) {
            this.trimmer = splitter.trimmer;
            this.omitEmptyStrings = splitter.omitEmptyStrings;
            this.limit = splitter.limit;
            this.f2593oT = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.applovin.exoplayer2.common.base.AbstractC1060b
        /* renamed from: fa, reason: merged with bridge method [inline-methods] */
        public String mo3612eT() {
            int mo3624aP;
            int i2 = this.f2594oU;
            while (true) {
                int i3 = this.f2594oU;
                if (i3 != -1) {
                    mo3624aP = mo3624aP(i3);
                    if (mo3624aP == -1) {
                        mo3624aP = this.f2593oT.length();
                        this.f2594oU = -1;
                    } else {
                        this.f2594oU = mo3625aQ(mo3624aP);
                    }
                    int i4 = this.f2594oU;
                    if (i4 == i2) {
                        int i5 = i4 + 1;
                        this.f2594oU = i5;
                        if (i5 > this.f2593oT.length()) {
                            this.f2594oU = -1;
                        }
                    } else {
                        while (i2 < mo3624aP && this.trimmer.matches(this.f2593oT.charAt(i2))) {
                            i2++;
                        }
                        while (mo3624aP > i2 && this.trimmer.matches(this.f2593oT.charAt(mo3624aP - 1))) {
                            mo3624aP--;
                        }
                        if (!this.omitEmptyStrings || i2 != mo3624aP) {
                            break;
                        }
                        i2 = this.f2594oU;
                    }
                } else {
                    return m3632eU();
                }
            }
            int i6 = this.limit;
            if (i6 == 1) {
                mo3624aP = this.f2593oT.length();
                this.f2594oU = -1;
                while (mo3624aP > i2 && this.trimmer.matches(this.f2593oT.charAt(mo3624aP - 1))) {
                    mo3624aP--;
                }
            } else {
                this.limit = i6 - 1;
            }
            return this.f2593oT.subSequence(i2, mo3624aP).toString();
        }
    }
}
