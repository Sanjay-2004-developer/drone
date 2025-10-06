package com.zyyoona7.wheel;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.media.AudioManager;
import android.media.SoundPool;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes4.dex */
public class WheelView<T> extends View implements Runnable {
    public static final int CURVED_ARC_DIRECTION_CENTER = 1;
    public static final int CURVED_ARC_DIRECTION_LEFT = 0;
    public static final int CURVED_ARC_DIRECTION_RIGHT = 2;
    private static final long DEFAULT_CLICK_CONFIRM = 120;
    public static final float DEFAULT_CURVED_FACTOR = 0.75f;
    private static final String DEFAULT_INTEGER_FORMAT = "%02d";
    private static final int DEFAULT_NORMAL_TEXT_COLOR = -12303292;
    private static final float DEFAULT_REFRACT_RATIO = 1.0f;
    private static final int DEFAULT_SCROLL_DURATION = 250;
    private static final int DEFAULT_SELECTED_TEXT_COLOR = -16777216;
    private static final int DEFAULT_VISIBLE_ITEM = 5;
    public static final int DIVIDER_TYPE_FILL = 0;
    public static final int DIVIDER_TYPE_WRAP = 1;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SCROLLING = 2;
    private static final String TAG = "WheelView";
    public static final int TEXT_ALIGN_CENTER = 1;
    public static final int TEXT_ALIGN_LEFT = 0;
    public static final int TEXT_ALIGN_RIGHT = 2;
    private boolean isAutoFitTextSize;
    private boolean isCurved;
    private boolean isCyclic;
    private boolean isDrawSelectedRect;
    private boolean isFlingScroll;
    private boolean isForceFinishScroll;
    private boolean isIntegerNeedFormat;
    private boolean isResetSelectedPosition;
    private boolean isShowDivider;
    private boolean isSoundEffect;
    private Typeface mBoldTypeface;
    private Camera mCamera;
    private int mCenterToBaselineY;
    private int mCenterX;
    private int mCenterY;
    private int mClipBottom;
    private int mClipLeft;
    private int mClipRight;
    private int mClipTop;
    private int mCurrentScrollPosition;
    private int mCurvedArcDirection;
    private float mCurvedArcDirectionFactor;
    private List<T> mDataList;
    private Paint.Cap mDividerCap;
    private int mDividerColor;
    private float mDividerOffset;
    private float mDividerPaddingForWrap;
    private float mDividerSize;
    private int mDividerType;
    private long mDownStartTime;
    private Rect mDrawRect;
    private Paint.FontMetrics mFontMetrics;
    private String mIntegerFormat;
    private boolean mIsBoldForSelectedItem;
    private int mItemHeight;
    private float mLastTouchY;
    private float mLineSpacing;
    private Matrix mMatrix;
    private int mMaxFlingVelocity;
    private int mMaxScrollY;
    private int mMaxTextWidth;
    private int mMinFlingVelocity;
    private int mMinScrollY;
    private Typeface mNormalTypeface;
    private OnItemSelectedListener<T> mOnItemSelectedListener;
    private OnWheelChangedListener mOnWheelChangedListener;
    private Paint mPaint;
    private float mRefractRatio;
    private int mScrollOffsetY;
    private int mScrolledY;
    private Scroller mScroller;
    private int mSelectedItemBottomLimit;
    private int mSelectedItemPosition;
    private int mSelectedItemTextColor;
    private int mSelectedItemTopLimit;
    private int mSelectedRectColor;
    private SoundHelper mSoundHelper;
    private int mStartX;
    private int mTextAlign;
    private float mTextBoundaryMargin;
    private int mTextColor;
    private float mTextSize;
    private VelocityTracker mVelocityTracker;
    private int mVisibleItems;
    private static final float DEFAULT_LINE_SPACING = dp2px(2.0f);
    private static final float DEFAULT_TEXT_SIZE = sp2px(15.0f);
    private static final float DEFAULT_TEXT_BOUNDARY_MARGIN = dp2px(2.0f);
    private static final float DEFAULT_DIVIDER_HEIGHT = dp2px(1.0f);

    @Retention(RetentionPolicy.SOURCE)
    public @interface CurvedArcDirection {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DividerType {
    }

    public interface OnItemSelectedListener<T> {
        void onItemSelected(WheelView<T> wheelView, T t, int i2);
    }

    public interface OnWheelChangedListener {
        void onWheelItemChanged(int i2, int i3);

        void onWheelScroll(int i2);

        void onWheelScrollStateChanged(int i2);

        void onWheelSelected(int i2);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TextAlign {
    }

    protected void onItemSelected(T t, int i2) {
    }

    protected void onWheelItemChanged(int i2, int i3) {
    }

    protected void onWheelScroll(int i2) {
    }

    protected void onWheelScrollStateChanged(int i2) {
    }

    protected void onWheelSelected(int i2) {
    }

    public WheelView(Context context) {
        this(context, null);
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WheelView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mPaint = new Paint(1);
        this.mDividerCap = Paint.Cap.ROUND;
        this.mDataList = new ArrayList(1);
        this.isResetSelectedPosition = false;
        this.mScrolledY = 0;
        this.isForceFinishScroll = false;
        this.mIsBoldForSelectedItem = false;
        this.mNormalTypeface = null;
        this.mBoldTypeface = null;
        this.isSoundEffect = false;
        initAttrsAndDefault(context, attributeSet);
        initValue(context);
    }

    private void initAttrsAndDefault(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8728R.styleable.WheelView);
        this.mTextSize = obtainStyledAttributes.getDimension(C8728R.styleable.WheelView_wv_textSize, DEFAULT_TEXT_SIZE);
        this.isAutoFitTextSize = obtainStyledAttributes.getBoolean(C8728R.styleable.WheelView_wv_autoFitTextSize, false);
        this.mTextAlign = obtainStyledAttributes.getInt(C8728R.styleable.WheelView_wv_textAlign, 1);
        int i2 = C8728R.styleable.WheelView_wv_textBoundaryMargin;
        float f2 = DEFAULT_TEXT_BOUNDARY_MARGIN;
        this.mTextBoundaryMargin = obtainStyledAttributes.getDimension(i2, f2);
        this.mTextColor = obtainStyledAttributes.getColor(C8728R.styleable.WheelView_wv_normalItemTextColor, DEFAULT_NORMAL_TEXT_COLOR);
        this.mSelectedItemTextColor = obtainStyledAttributes.getColor(C8728R.styleable.WheelView_wv_selectedItemTextColor, -16777216);
        this.mLineSpacing = obtainStyledAttributes.getDimension(C8728R.styleable.WheelView_wv_lineSpacing, DEFAULT_LINE_SPACING);
        this.isIntegerNeedFormat = obtainStyledAttributes.getBoolean(C8728R.styleable.WheelView_wv_integerNeedFormat, false);
        String string = obtainStyledAttributes.getString(C8728R.styleable.WheelView_wv_integerFormat);
        this.mIntegerFormat = string;
        if (TextUtils.isEmpty(string)) {
            this.mIntegerFormat = DEFAULT_INTEGER_FORMAT;
        }
        int i3 = obtainStyledAttributes.getInt(C8728R.styleable.WheelView_wv_visibleItems, 5);
        this.mVisibleItems = i3;
        this.mVisibleItems = adjustVisibleItems(i3);
        int i4 = obtainStyledAttributes.getInt(C8728R.styleable.WheelView_wv_selectedItemPosition, 0);
        this.mSelectedItemPosition = i4;
        this.mCurrentScrollPosition = i4;
        this.isCyclic = obtainStyledAttributes.getBoolean(C8728R.styleable.WheelView_wv_cyclic, false);
        this.isShowDivider = obtainStyledAttributes.getBoolean(C8728R.styleable.WheelView_wv_showDivider, false);
        this.mDividerType = obtainStyledAttributes.getInt(C8728R.styleable.WheelView_wv_dividerType, 0);
        this.mDividerSize = obtainStyledAttributes.getDimension(C8728R.styleable.WheelView_wv_dividerHeight, DEFAULT_DIVIDER_HEIGHT);
        this.mDividerColor = obtainStyledAttributes.getColor(C8728R.styleable.WheelView_wv_dividerColor, -16777216);
        this.mDividerPaddingForWrap = obtainStyledAttributes.getDimension(C8728R.styleable.WheelView_wv_dividerPaddingForWrap, f2);
        this.mDividerOffset = obtainStyledAttributes.getDimensionPixelOffset(C8728R.styleable.WheelView_wv_dividerOffset, 0);
        this.isDrawSelectedRect = obtainStyledAttributes.getBoolean(C8728R.styleable.WheelView_wv_drawSelectedRect, false);
        this.mSelectedRectColor = obtainStyledAttributes.getColor(C8728R.styleable.WheelView_wv_selectedRectColor, 0);
        this.isCurved = obtainStyledAttributes.getBoolean(C8728R.styleable.WheelView_wv_curved, true);
        this.mCurvedArcDirection = obtainStyledAttributes.getInt(C8728R.styleable.WheelView_wv_curvedArcDirection, 1);
        this.mCurvedArcDirectionFactor = obtainStyledAttributes.getFloat(C8728R.styleable.WheelView_wv_curvedArcDirectionFactor, 0.75f);
        float f3 = obtainStyledAttributes.getFloat(C8728R.styleable.WheelView_wv_curvedRefractRatio, 0.9f);
        float f4 = obtainStyledAttributes.getFloat(C8728R.styleable.WheelView_wv_refractRatio, 1.0f);
        this.mRefractRatio = f4;
        if (this.isCurved) {
            f4 = Math.min(f3, f4);
        }
        this.mRefractRatio = f4;
        if (f4 > 1.0f) {
            this.mRefractRatio = 1.0f;
        } else if (f4 < 0.0f) {
            this.mRefractRatio = 1.0f;
        }
        obtainStyledAttributes.recycle();
    }

    private void initValue(Context context) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mScroller = new Scroller(context);
        this.mDrawRect = new Rect();
        this.mCamera = new Camera();
        this.mMatrix = new Matrix();
        if (!isInEditMode()) {
            this.mSoundHelper = SoundHelper.obtain();
            initDefaultVolume(context);
        }
        calculateTextSize();
        updateTextAlign();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SoundHelper soundHelper = this.mSoundHelper;
        if (soundHelper != null) {
            soundHelper.release();
        }
    }

    private void initDefaultVolume(Context context) {
        if (((AudioManager) context.getSystemService("audio")) != null) {
            this.mSoundHelper.setPlayVolume((r4.getStreamVolume(3) * 1.0f) / r4.getStreamMaxVolume(3));
            return;
        }
        this.mSoundHelper.setPlayVolume(0.3f);
    }

    private void calculateTextSize() {
        this.mPaint.setTextSize(this.mTextSize);
        for (int i2 = 0; i2 < this.mDataList.size(); i2++) {
            this.mMaxTextWidth = Math.max((int) this.mPaint.measureText(getDataText(this.mDataList.get(i2))), this.mMaxTextWidth);
        }
        Paint.FontMetrics fontMetrics = this.mPaint.getFontMetrics();
        this.mFontMetrics = fontMetrics;
        this.mItemHeight = (int) ((fontMetrics.bottom - this.mFontMetrics.top) + this.mLineSpacing);
    }

    private void updateTextAlign() {
        int i2 = this.mTextAlign;
        if (i2 == 0) {
            this.mPaint.setTextAlign(Paint.Align.LEFT);
        } else if (i2 == 2) {
            this.mPaint.setTextAlign(Paint.Align.RIGHT);
        } else {
            this.mPaint.setTextAlign(Paint.Align.CENTER);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        int paddingTop;
        if (this.isCurved) {
            paddingTop = (int) ((((this.mItemHeight * this.mVisibleItems) * 2) / 3.141592653589793d) + getPaddingTop() + getPaddingBottom());
        } else {
            paddingTop = (this.mItemHeight * this.mVisibleItems) + getPaddingTop() + getPaddingBottom();
        }
        int paddingLeft = (int) (this.mMaxTextWidth + getPaddingLeft() + getPaddingRight() + (this.mTextBoundaryMargin * 2.0f));
        if (this.isCurved) {
            paddingLeft += (int) (Math.sin(0.06544984694978735d) * paddingTop);
        }
        setMeasuredDimension(resolveSizeAndState(paddingLeft, i2, 0), resolveSizeAndState(paddingTop, i3, 0));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.mDrawRect.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.mCenterX = this.mDrawRect.centerX();
        this.mCenterY = this.mDrawRect.centerY();
        int i6 = this.mItemHeight;
        float f2 = this.mDividerOffset;
        this.mSelectedItemTopLimit = (int) ((r3 - (i6 / 2)) - f2);
        this.mSelectedItemBottomLimit = (int) (r3 + (i6 / 2) + f2);
        this.mClipLeft = getPaddingLeft();
        this.mClipTop = getPaddingTop();
        this.mClipRight = getWidth() - getPaddingRight();
        this.mClipBottom = getHeight() - getPaddingBottom();
        calculateDrawStart();
        calculateLimitY();
        int calculateItemDistance = calculateItemDistance(this.mSelectedItemPosition);
        if (calculateItemDistance > 0) {
            doScroll(calculateItemDistance);
        }
    }

    private void calculateDrawStart() {
        int i2 = this.mTextAlign;
        if (i2 == 0) {
            this.mStartX = (int) (getPaddingLeft() + this.mTextBoundaryMargin);
        } else if (i2 == 2) {
            this.mStartX = (int) ((getWidth() - getPaddingRight()) - this.mTextBoundaryMargin);
        } else {
            this.mStartX = getWidth() / 2;
        }
        this.mCenterToBaselineY = (int) (this.mFontMetrics.ascent + ((this.mFontMetrics.descent - this.mFontMetrics.ascent) / 2.0f));
    }

    private void calculateLimitY() {
        boolean z = this.isCyclic;
        this.mMinScrollY = z ? Integer.MIN_VALUE : 0;
        this.mMaxScrollY = z ? Integer.MAX_VALUE : (this.mDataList.size() - 1) * this.mItemHeight;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0032  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onDraw(android.graphics.Canvas r5) {
        /*
            r4 = this;
            super.onDraw(r5)
            r4.drawSelectedRect(r5)
            r4.drawDivider(r5)
            int r0 = r4.mScrollOffsetY
            int r1 = r4.dividedItemHeight()
            int r0 = r0 / r1
            int r1 = r4.mScrollOffsetY
            int r2 = r4.dividedItemHeight()
            int r1 = r1 % r2
            int r2 = r4.mVisibleItems
            int r2 = r2 + 1
            int r2 = r2 / 2
            if (r1 >= 0) goto L25
            int r3 = r0 - r2
            int r3 = r3 + (-1)
        L23:
            int r0 = r0 + r2
            goto L30
        L25:
            if (r1 <= 0) goto L2d
            int r3 = r0 - r2
            int r0 = r0 + r2
            int r0 = r0 + 1
            goto L30
        L2d:
            int r3 = r0 - r2
            goto L23
        L30:
            if (r3 >= r0) goto L40
            boolean r2 = r4.isCurved
            if (r2 == 0) goto L3a
            r4.draw3DItem(r5, r3, r1)
            goto L3d
        L3a:
            r4.drawItem(r5, r3, r1)
        L3d:
            int r3 = r3 + 1
            goto L30
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zyyoona7.wheel.WheelView.onDraw(android.graphics.Canvas):void");
    }

    private void drawSelectedRect(Canvas canvas) {
        if (this.isDrawSelectedRect) {
            this.mPaint.setColor(this.mSelectedRectColor);
            canvas.drawRect(this.mClipLeft, this.mSelectedItemTopLimit, this.mClipRight, this.mSelectedItemBottomLimit, this.mPaint);
        }
    }

    private void drawDivider(Canvas canvas) {
        if (this.isShowDivider) {
            this.mPaint.setColor(this.mDividerColor);
            float strokeWidth = this.mPaint.getStrokeWidth();
            this.mPaint.setStrokeJoin(Paint.Join.ROUND);
            this.mPaint.setStrokeCap(Paint.Cap.ROUND);
            this.mPaint.setStrokeWidth(this.mDividerSize);
            if (this.mDividerType == 0) {
                float f2 = this.mClipLeft;
                int i2 = this.mSelectedItemTopLimit;
                canvas.drawLine(f2, i2, this.mClipRight, i2, this.mPaint);
                float f3 = this.mClipLeft;
                int i3 = this.mSelectedItemBottomLimit;
                canvas.drawLine(f3, i3, this.mClipRight, i3, this.mPaint);
            } else {
                int i4 = this.mCenterX;
                int i5 = this.mMaxTextWidth;
                float f4 = this.mDividerPaddingForWrap;
                int i6 = (int) ((i4 - (i5 / 2)) - f4);
                int i7 = (int) (i4 + (i5 / 2) + f4);
                int i8 = this.mClipLeft;
                if (i6 < i8) {
                    i6 = i8;
                }
                int i9 = this.mClipRight;
                if (i7 > i9) {
                    i7 = i9;
                }
                float f5 = i6;
                int i10 = this.mSelectedItemTopLimit;
                float f6 = i7;
                canvas.drawLine(f5, i10, f6, i10, this.mPaint);
                int i11 = this.mSelectedItemBottomLimit;
                canvas.drawLine(f5, i11, f6, i11, this.mPaint);
            }
            this.mPaint.setStrokeWidth(strokeWidth);
        }
    }

    private void drawItem(Canvas canvas, int i2, int i3) {
        String dataByIndex = getDataByIndex(i2);
        if (dataByIndex == null) {
            return;
        }
        int dividedItemHeight = ((i2 - (this.mScrollOffsetY / dividedItemHeight())) * this.mItemHeight) - i3;
        int i4 = this.mStartX;
        int remeasureTextSize = this.isAutoFitTextSize ? remeasureTextSize(dataByIndex) : this.mCenterToBaselineY;
        if (Math.abs(dividedItemHeight) <= 0) {
            this.mPaint.setColor(this.mSelectedItemTextColor);
            clipAndDraw2DText(canvas, dataByIndex, this.mSelectedItemTopLimit, this.mSelectedItemBottomLimit, dividedItemHeight, remeasureTextSize);
        } else if (dividedItemHeight > 0 && dividedItemHeight < this.mItemHeight) {
            this.mPaint.setColor(this.mSelectedItemTextColor);
            clipAndDraw2DText(canvas, dataByIndex, this.mSelectedItemTopLimit, this.mSelectedItemBottomLimit, dividedItemHeight, remeasureTextSize);
            this.mPaint.setColor(this.mTextColor);
            float textSize = this.mPaint.getTextSize();
            this.mPaint.setTextSize(this.mRefractRatio * textSize);
            changeTypefaceIfBoldForSelectedItem();
            clipAndDraw2DText(canvas, dataByIndex, this.mSelectedItemBottomLimit, this.mClipBottom, dividedItemHeight, remeasureTextSize);
            this.mPaint.setTextSize(textSize);
            resetTypefaceIfBoldForSelectedItem();
        } else if (dividedItemHeight < 0 && dividedItemHeight > (-this.mItemHeight)) {
            this.mPaint.setColor(this.mSelectedItemTextColor);
            clipAndDraw2DText(canvas, dataByIndex, this.mSelectedItemTopLimit, this.mSelectedItemBottomLimit, dividedItemHeight, remeasureTextSize);
            this.mPaint.setColor(this.mTextColor);
            float textSize2 = this.mPaint.getTextSize();
            this.mPaint.setTextSize(this.mRefractRatio * textSize2);
            changeTypefaceIfBoldForSelectedItem();
            clipAndDraw2DText(canvas, dataByIndex, this.mClipTop, this.mSelectedItemTopLimit, dividedItemHeight, remeasureTextSize);
            this.mPaint.setTextSize(textSize2);
            resetTypefaceIfBoldForSelectedItem();
        } else {
            this.mPaint.setColor(this.mTextColor);
            float textSize3 = this.mPaint.getTextSize();
            this.mPaint.setTextSize(this.mRefractRatio * textSize3);
            changeTypefaceIfBoldForSelectedItem();
            clipAndDraw2DText(canvas, dataByIndex, this.mClipTop, this.mClipBottom, dividedItemHeight, remeasureTextSize);
            this.mPaint.setTextSize(textSize3);
            resetTypefaceIfBoldForSelectedItem();
        }
        if (this.isAutoFitTextSize) {
            this.mPaint.setTextSize(this.mTextSize);
            this.mStartX = i4;
        }
    }

    private void clipAndDraw2DText(Canvas canvas, String str, int i2, int i3, int i4, int i5) {
        canvas.save();
        canvas.clipRect(this.mClipLeft, i2, this.mClipRight, i3);
        canvas.drawText(str, 0, str.length(), this.mStartX, (this.mCenterY + i4) - i5, this.mPaint);
        canvas.restore();
    }

    private int remeasureTextSize(String str) {
        float f2;
        float measureText = this.mPaint.measureText(str);
        float width = getWidth();
        float f3 = this.mTextBoundaryMargin * 2.0f;
        if (f3 > width / 10.0f) {
            f2 = (width * 9.0f) / 10.0f;
            f3 = f2 / 10.0f;
        } else {
            f2 = width - f3;
        }
        if (f2 <= 0.0f) {
            return this.mCenterToBaselineY;
        }
        float f4 = this.mTextSize;
        while (measureText > f2) {
            f4 -= 1.0f;
            if (f4 <= 0.0f) {
                break;
            }
            this.mPaint.setTextSize(f4);
            measureText = this.mPaint.measureText(str);
        }
        recalculateStartX(f3 / 2.0f);
        return recalculateCenterToBaselineY();
    }

    private void recalculateStartX(float f2) {
        int i2 = this.mTextAlign;
        if (i2 == 0) {
            this.mStartX = (int) f2;
        } else if (i2 == 2) {
            this.mStartX = (int) (getWidth() - f2);
        } else {
            this.mStartX = getWidth() / 2;
        }
    }

    private int recalculateCenterToBaselineY() {
        Paint.FontMetrics fontMetrics = this.mPaint.getFontMetrics();
        return (int) (fontMetrics.ascent + ((fontMetrics.descent - fontMetrics.ascent) / 2.0f));
    }

    private void draw3DItem(Canvas canvas, int i2, int i3) {
        String dataByIndex = getDataByIndex(i2);
        if (dataByIndex == null) {
            return;
        }
        int height = ((getHeight() - getPaddingTop()) - getPaddingBottom()) / 2;
        int dividedItemHeight = ((i2 - (this.mScrollOffsetY / dividedItemHeight())) * this.mItemHeight) - i3;
        double d2 = height;
        if (Math.abs(dividedItemHeight) > (3.141592653589793d * d2) / 2.0d) {
            return;
        }
        double d3 = dividedItemHeight / d2;
        float degrees = (float) Math.toDegrees(-d3);
        float sin = (float) (Math.sin(d3) * d2);
        float cos = (float) ((1.0d - Math.cos(d3)) * d2);
        int cos2 = (int) (Math.cos(d3) * 255.0d);
        int i4 = this.mStartX;
        int remeasureTextSize = this.isAutoFitTextSize ? remeasureTextSize(dataByIndex) : this.mCenterToBaselineY;
        if (Math.abs(dividedItemHeight) <= 0) {
            this.mPaint.setColor(this.mSelectedItemTextColor);
            this.mPaint.setAlpha(255);
            clipAndDraw3DText(canvas, dataByIndex, this.mSelectedItemTopLimit, this.mSelectedItemBottomLimit, degrees, sin, cos, remeasureTextSize);
        } else if (dividedItemHeight > 0 && dividedItemHeight < this.mItemHeight) {
            this.mPaint.setColor(this.mSelectedItemTextColor);
            this.mPaint.setAlpha(255);
            clipAndDraw3DText(canvas, dataByIndex, this.mSelectedItemTopLimit, this.mSelectedItemBottomLimit, degrees, sin, cos, remeasureTextSize);
            this.mPaint.setColor(this.mTextColor);
            this.mPaint.setAlpha(cos2);
            float textSize = this.mPaint.getTextSize();
            this.mPaint.setTextSize(this.mRefractRatio * textSize);
            changeTypefaceIfBoldForSelectedItem();
            clipAndDraw3DText(canvas, dataByIndex, this.mSelectedItemBottomLimit, this.mClipBottom, degrees, sin, cos, recalculateCenterToBaselineY());
            this.mPaint.setTextSize(textSize);
            resetTypefaceIfBoldForSelectedItem();
        } else if (dividedItemHeight < 0 && dividedItemHeight > (-this.mItemHeight)) {
            this.mPaint.setColor(this.mSelectedItemTextColor);
            this.mPaint.setAlpha(255);
            clipAndDraw3DText(canvas, dataByIndex, this.mSelectedItemTopLimit, this.mSelectedItemBottomLimit, degrees, sin, cos, remeasureTextSize);
            this.mPaint.setColor(this.mTextColor);
            this.mPaint.setAlpha(cos2);
            float textSize2 = this.mPaint.getTextSize();
            this.mPaint.setTextSize(this.mRefractRatio * textSize2);
            changeTypefaceIfBoldForSelectedItem();
            clipAndDraw3DText(canvas, dataByIndex, this.mClipTop, this.mSelectedItemTopLimit, degrees, sin, cos, recalculateCenterToBaselineY());
            this.mPaint.setTextSize(textSize2);
            resetTypefaceIfBoldForSelectedItem();
        } else {
            this.mPaint.setColor(this.mTextColor);
            this.mPaint.setAlpha(cos2);
            float textSize3 = this.mPaint.getTextSize();
            this.mPaint.setTextSize(this.mRefractRatio * textSize3);
            changeTypefaceIfBoldForSelectedItem();
            clipAndDraw3DText(canvas, dataByIndex, this.mClipTop, this.mClipBottom, degrees, sin, cos, recalculateCenterToBaselineY());
            this.mPaint.setTextSize(textSize3);
            resetTypefaceIfBoldForSelectedItem();
        }
        if (this.isAutoFitTextSize) {
            this.mPaint.setTextSize(this.mTextSize);
            this.mStartX = i4;
        }
    }

    private void clipAndDraw3DText(Canvas canvas, String str, int i2, int i3, float f2, float f3, float f4, int i4) {
        canvas.save();
        canvas.clipRect(this.mClipLeft, i2, this.mClipRight, i3);
        draw3DText(canvas, str, f2, f3, f4, i4);
        canvas.restore();
    }

    private void draw3DText(Canvas canvas, String str, float f2, float f3, float f4, int i2) {
        this.mCamera.save();
        this.mCamera.translate(0.0f, 0.0f, f4);
        this.mCamera.rotateX(f2);
        this.mCamera.getMatrix(this.mMatrix);
        this.mCamera.restore();
        int i3 = this.mCenterX;
        float f5 = i3;
        int i4 = this.mCurvedArcDirection;
        if (i4 == 0) {
            f5 = (this.mCurvedArcDirectionFactor + 1.0f) * i3;
        } else if (i4 == 2) {
            f5 = i3 * (1.0f - this.mCurvedArcDirectionFactor);
        }
        float f6 = this.mCenterY + f3;
        this.mMatrix.preTranslate(-f5, -f6);
        this.mMatrix.postTranslate(f5, f6);
        canvas.concat(this.mMatrix);
        canvas.drawText(str, 0, str.length(), this.mStartX, f6 - i2, this.mPaint);
    }

    private void changeTypefaceIfBoldForSelectedItem() {
        if (this.mIsBoldForSelectedItem) {
            this.mPaint.setTypeface(this.mNormalTypeface);
        }
    }

    private void resetTypefaceIfBoldForSelectedItem() {
        if (this.mIsBoldForSelectedItem) {
            this.mPaint.setTypeface(this.mBoldTypeface);
        }
    }

    private String getDataByIndex(int i2) {
        int size = this.mDataList.size();
        if (size == 0) {
            return null;
        }
        if (this.isCyclic) {
            int i3 = i2 % size;
            if (i3 < 0) {
                i3 += size;
            }
            return getDataText(this.mDataList.get(i3));
        }
        if (i2 < 0 || i2 >= size) {
            return null;
        }
        return getDataText(this.mDataList.get(i2));
    }

    protected String getDataText(T t) {
        if (t == 0) {
            return "";
        }
        if (t instanceof IWheelEntity) {
            return ((IWheelEntity) t).getWheelText();
        }
        if (t instanceof Integer) {
            return this.isIntegerNeedFormat ? String.format(Locale.getDefault(), this.mIntegerFormat, t) : String.valueOf(t);
        }
        if (t instanceof String) {
            return (String) t;
        }
        return t.toString();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || this.mDataList.isEmpty()) {
            return super.onTouchEvent(motionEvent);
        }
        initVelocityTracker();
        this.mVelocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if (!this.mScroller.isFinished()) {
                this.mScroller.forceFinished(true);
                this.isForceFinishScroll = true;
            }
            this.mLastTouchY = motionEvent.getY();
            this.mDownStartTime = System.currentTimeMillis();
        } else if (actionMasked == 1) {
            this.isForceFinishScroll = false;
            this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxFlingVelocity);
            float yVelocity = this.mVelocityTracker.getYVelocity();
            if (Math.abs(yVelocity) > this.mMinFlingVelocity) {
                this.mScroller.forceFinished(true);
                this.isFlingScroll = true;
                this.mScroller.fling(0, this.mScrollOffsetY, 0, (int) (-yVelocity), 0, 0, this.mMinScrollY, this.mMaxScrollY);
            } else {
                int y = System.currentTimeMillis() - this.mDownStartTime <= DEFAULT_CLICK_CONFIRM ? (int) (motionEvent.getY() - this.mCenterY) : 0;
                int calculateDistanceToEndPoint = y + calculateDistanceToEndPoint((this.mScrollOffsetY + y) % dividedItemHeight());
                boolean z = calculateDistanceToEndPoint < 0 && this.mScrollOffsetY + calculateDistanceToEndPoint >= this.mMinScrollY;
                boolean z2 = calculateDistanceToEndPoint > 0 && this.mScrollOffsetY + calculateDistanceToEndPoint <= this.mMaxScrollY;
                if (z || z2) {
                    this.mScroller.startScroll(0, this.mScrollOffsetY, 0, calculateDistanceToEndPoint);
                }
            }
            invalidateIfYChanged();
            ViewCompat.postOnAnimation(this, this);
            recycleVelocityTracker();
        } else if (actionMasked == 2) {
            float y2 = motionEvent.getY();
            float f2 = y2 - this.mLastTouchY;
            OnWheelChangedListener onWheelChangedListener = this.mOnWheelChangedListener;
            if (onWheelChangedListener != null) {
                onWheelChangedListener.onWheelScrollStateChanged(1);
            }
            onWheelScrollStateChanged(1);
            if (Math.abs(f2) >= 1.0f) {
                doScroll((int) (-f2));
                this.mLastTouchY = y2;
                invalidateIfYChanged();
            }
        } else if (actionMasked == 3) {
            recycleVelocityTracker();
        }
        return true;
    }

    private void initVelocityTracker() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private void doScroll(int i2) {
        int i3 = this.mScrollOffsetY + i2;
        this.mScrollOffsetY = i3;
        if (this.isCyclic) {
            return;
        }
        int i4 = this.mMinScrollY;
        if (i3 < i4) {
            this.mScrollOffsetY = i4;
            return;
        }
        int i5 = this.mMaxScrollY;
        if (i3 > i5) {
            this.mScrollOffsetY = i5;
        }
    }

    private void invalidateIfYChanged() {
        int i2 = this.mScrollOffsetY;
        if (i2 != this.mScrolledY) {
            this.mScrolledY = i2;
            OnWheelChangedListener onWheelChangedListener = this.mOnWheelChangedListener;
            if (onWheelChangedListener != null) {
                onWheelChangedListener.onWheelScroll(i2);
            }
            onWheelScroll(this.mScrollOffsetY);
            observeItemChanged();
            invalidate();
        }
    }

    private void observeItemChanged() {
        int i2 = this.mCurrentScrollPosition;
        int currentPosition = getCurrentPosition();
        if (i2 != currentPosition) {
            OnWheelChangedListener onWheelChangedListener = this.mOnWheelChangedListener;
            if (onWheelChangedListener != null) {
                onWheelChangedListener.onWheelItemChanged(i2, currentPosition);
            }
            onWheelItemChanged(i2, currentPosition);
            playSoundEffect();
            this.mCurrentScrollPosition = currentPosition;
        }
    }

    public void playSoundEffect() {
        SoundHelper soundHelper = this.mSoundHelper;
        if (soundHelper == null || !this.isSoundEffect) {
            return;
        }
        soundHelper.playSoundEffect();
    }

    public void forceFinishScroll() {
        if (this.mScroller.isFinished()) {
            return;
        }
        this.mScroller.forceFinished(true);
    }

    public void abortFinishScroll() {
        if (this.mScroller.isFinished()) {
            return;
        }
        this.mScroller.abortAnimation();
    }

    private int calculateDistanceToEndPoint(int i2) {
        int abs = Math.abs(i2);
        int i3 = this.mItemHeight;
        return abs > i3 / 2 ? this.mScrollOffsetY < 0 ? (-i3) - i2 : i3 - i2 : -i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.mScroller.isFinished() && !this.isForceFinishScroll && !this.isFlingScroll) {
            if (this.mItemHeight == 0) {
                return;
            }
            OnWheelChangedListener onWheelChangedListener = this.mOnWheelChangedListener;
            if (onWheelChangedListener != null) {
                onWheelChangedListener.onWheelScrollStateChanged(0);
            }
            onWheelScrollStateChanged(0);
            int currentPosition = getCurrentPosition();
            if (currentPosition == this.mSelectedItemPosition) {
                return;
            }
            this.mSelectedItemPosition = currentPosition;
            this.mCurrentScrollPosition = currentPosition;
            OnItemSelectedListener<T> onItemSelectedListener = this.mOnItemSelectedListener;
            if (onItemSelectedListener != null) {
                onItemSelectedListener.onItemSelected(this, this.mDataList.get(currentPosition), this.mSelectedItemPosition);
            }
            onItemSelected(this.mDataList.get(this.mSelectedItemPosition), this.mSelectedItemPosition);
            OnWheelChangedListener onWheelChangedListener2 = this.mOnWheelChangedListener;
            if (onWheelChangedListener2 != null) {
                onWheelChangedListener2.onWheelSelected(this.mSelectedItemPosition);
            }
            onWheelSelected(this.mSelectedItemPosition);
        }
        if (this.mScroller.computeScrollOffset()) {
            int i2 = this.mScrollOffsetY;
            int currY = this.mScroller.getCurrY();
            this.mScrollOffsetY = currY;
            if (i2 != currY) {
                OnWheelChangedListener onWheelChangedListener3 = this.mOnWheelChangedListener;
                if (onWheelChangedListener3 != null) {
                    onWheelChangedListener3.onWheelScrollStateChanged(2);
                }
                onWheelScrollStateChanged(2);
            }
            invalidateIfYChanged();
            ViewCompat.postOnAnimation(this, this);
            return;
        }
        if (this.isFlingScroll) {
            this.isFlingScroll = false;
            Scroller scroller = this.mScroller;
            int i3 = this.mScrollOffsetY;
            scroller.startScroll(0, i3, 0, calculateDistanceToEndPoint(i3 % dividedItemHeight()));
            invalidateIfYChanged();
            ViewCompat.postOnAnimation(this, this);
        }
    }

    private int getCurrentPosition() {
        int dividedItemHeight;
        if (this.mDataList.isEmpty()) {
            return -1;
        }
        int i2 = this.mScrollOffsetY;
        if (i2 < 0) {
            dividedItemHeight = (i2 - (this.mItemHeight / 2)) / dividedItemHeight();
        } else {
            dividedItemHeight = (i2 + (this.mItemHeight / 2)) / dividedItemHeight();
        }
        int size = dividedItemHeight % this.mDataList.size();
        return size < 0 ? size + this.mDataList.size() : size;
    }

    private int dividedItemHeight() {
        int i2 = this.mItemHeight;
        if (i2 > 0) {
            return i2;
        }
        return 1;
    }

    public boolean isSoundEffect() {
        return this.isSoundEffect;
    }

    public void setSoundEffect(boolean z) {
        this.isSoundEffect = z;
    }

    public void setSoundEffectResource(int i2) {
        SoundHelper soundHelper = this.mSoundHelper;
        if (soundHelper != null) {
            soundHelper.load(getContext(), i2);
        }
    }

    public float getPlayVolume() {
        SoundHelper soundHelper = this.mSoundHelper;
        if (soundHelper == null) {
            return 0.0f;
        }
        return soundHelper.getPlayVolume();
    }

    public void setPlayVolume(float f2) {
        SoundHelper soundHelper = this.mSoundHelper;
        if (soundHelper != null) {
            soundHelper.setPlayVolume(f2);
        }
    }

    public T getItemData(int i2) {
        if (isPositionInRange(i2)) {
            return this.mDataList.get(i2);
        }
        if (this.mDataList.size() > 0 && i2 >= this.mDataList.size()) {
            return this.mDataList.get(r2.size() - 1);
        }
        if (this.mDataList.size() <= 0 || i2 >= 0) {
            return null;
        }
        return this.mDataList.get(0);
    }

    public T getSelectedItemData() {
        return getItemData(this.mSelectedItemPosition);
    }

    public List<T> getData() {
        return this.mDataList;
    }

    public void setData(List<T> list) {
        if (list == null) {
            return;
        }
        this.mDataList = list;
        if (!this.isResetSelectedPosition && list.size() > 0) {
            if (this.mSelectedItemPosition >= this.mDataList.size()) {
                int size = this.mDataList.size() - 1;
                this.mSelectedItemPosition = size;
                this.mCurrentScrollPosition = size;
            }
        } else {
            this.mSelectedItemPosition = 0;
            this.mCurrentScrollPosition = 0;
        }
        forceFinishScroll();
        calculateTextSize();
        calculateLimitY();
        this.mScrollOffsetY = this.mSelectedItemPosition * this.mItemHeight;
        requestLayout();
        invalidate();
    }

    public boolean isResetSelectedPosition() {
        return this.isResetSelectedPosition;
    }

    public void setResetSelectedPosition(boolean z) {
        this.isResetSelectedPosition = z;
    }

    public float getTextSize() {
        return this.mTextSize;
    }

    public void setTextSize(float f2) {
        setTextSize(f2, false);
    }

    public void setTextSize(float f2, boolean z) {
        float f3 = this.mTextSize;
        if (z) {
            f2 = sp2px(f2);
        }
        this.mTextSize = f2;
        if (f3 == f2) {
            return;
        }
        forceFinishScroll();
        calculateTextSize();
        calculateDrawStart();
        calculateLimitY();
        this.mScrollOffsetY = this.mSelectedItemPosition * this.mItemHeight;
        requestLayout();
        invalidate();
    }

    public boolean isAutoFitTextSize() {
        return this.isAutoFitTextSize;
    }

    public void setAutoFitTextSize(boolean z) {
        this.isAutoFitTextSize = z;
        invalidate();
    }

    public Typeface getTypeface() {
        return this.mPaint.getTypeface();
    }

    public void setTypeface(Typeface typeface) {
        setTypeface(typeface, false);
    }

    public void setTypeface(Typeface typeface, boolean z) {
        if (typeface == null || this.mPaint.getTypeface() == typeface) {
            return;
        }
        forceFinishScroll();
        this.mIsBoldForSelectedItem = z;
        if (z) {
            if (typeface.isBold()) {
                this.mNormalTypeface = Typeface.create(typeface, 0);
                this.mBoldTypeface = typeface;
            } else {
                this.mNormalTypeface = typeface;
                this.mBoldTypeface = Typeface.create(typeface, 1);
            }
            this.mPaint.setTypeface(this.mBoldTypeface);
        } else {
            this.mPaint.setTypeface(typeface);
        }
        calculateTextSize();
        calculateDrawStart();
        this.mScrollOffsetY = this.mSelectedItemPosition * this.mItemHeight;
        calculateLimitY();
        requestLayout();
        invalidate();
    }

    public int getTextAlign() {
        return this.mTextAlign;
    }

    public void setTextAlign(int i2) {
        if (this.mTextAlign == i2) {
            return;
        }
        this.mTextAlign = i2;
        updateTextAlign();
        calculateDrawStart();
        invalidate();
    }

    public int getNormalItemTextColor() {
        return this.mTextColor;
    }

    public void setNormalItemTextColorRes(int i2) {
        setNormalItemTextColor(ContextCompat.getColor(getContext(), i2));
    }

    public void setNormalItemTextColor(int i2) {
        if (this.mTextColor == i2) {
            return;
        }
        this.mTextColor = i2;
        invalidate();
    }

    public int getSelectedItemTextColor() {
        return this.mSelectedItemTextColor;
    }

    public void setSelectedItemTextColorRes(int i2) {
        setSelectedItemTextColor(ContextCompat.getColor(getContext(), i2));
    }

    public void setSelectedItemTextColor(int i2) {
        if (this.mSelectedItemTextColor == i2) {
            return;
        }
        this.mSelectedItemTextColor = i2;
        invalidate();
    }

    public float getTextBoundaryMargin() {
        return this.mTextBoundaryMargin;
    }

    public void setTextBoundaryMargin(float f2) {
        setTextBoundaryMargin(f2, false);
    }

    public void setTextBoundaryMargin(float f2, boolean z) {
        float f3 = this.mTextBoundaryMargin;
        if (z) {
            f2 = dp2px(f2);
        }
        this.mTextBoundaryMargin = f2;
        if (f3 == f2) {
            return;
        }
        requestLayout();
        invalidate();
    }

    public float getLineSpacing() {
        return this.mLineSpacing;
    }

    public void setLineSpacing(float f2) {
        setLineSpacing(f2, false);
    }

    public void setLineSpacing(float f2, boolean z) {
        float f3 = this.mLineSpacing;
        if (z) {
            f2 = dp2px(f2);
        }
        this.mLineSpacing = f2;
        if (f3 == f2) {
            return;
        }
        this.mScrollOffsetY = 0;
        calculateTextSize();
        requestLayout();
        invalidate();
    }

    public boolean isIntegerNeedFormat() {
        return this.isIntegerNeedFormat;
    }

    public void setIntegerNeedFormat(boolean z) {
        if (this.isIntegerNeedFormat == z) {
            return;
        }
        this.isIntegerNeedFormat = z;
        calculateTextSize();
        requestLayout();
        invalidate();
    }

    public void setIntegerNeedFormat(String str) {
        this.isIntegerNeedFormat = true;
        this.mIntegerFormat = str;
        calculateTextSize();
        requestLayout();
        invalidate();
    }

    public String getIntegerFormat() {
        return this.mIntegerFormat;
    }

    public void setIntegerFormat(String str) {
        if (TextUtils.isEmpty(str) || str.equals(this.mIntegerFormat)) {
            return;
        }
        this.mIntegerFormat = str;
        calculateTextSize();
        requestLayout();
        invalidate();
    }

    public int getVisibleItems() {
        return this.mVisibleItems;
    }

    public void setVisibleItems(int i2) {
        if (this.mVisibleItems == i2) {
            return;
        }
        this.mVisibleItems = adjustVisibleItems(i2);
        this.mScrollOffsetY = 0;
        requestLayout();
        invalidate();
    }

    private int adjustVisibleItems(int i2) {
        return Math.abs(((i2 / 2) * 2) + 1);
    }

    public boolean isCyclic() {
        return this.isCyclic;
    }

    public void setCyclic(boolean z) {
        if (this.isCyclic == z) {
            return;
        }
        this.isCyclic = z;
        forceFinishScroll();
        calculateLimitY();
        this.mScrollOffsetY = this.mSelectedItemPosition * this.mItemHeight;
        invalidate();
    }

    public int getSelectedItemPosition() {
        return this.mSelectedItemPosition;
    }

    public void setSelectedItemPosition(int i2) {
        setSelectedItemPosition(i2, false);
    }

    public void setSelectedItemPosition(int i2, boolean z) {
        setSelectedItemPosition(i2, z, 0);
    }

    public void setSelectedItemPosition(int i2, boolean z, int i3) {
        int calculateItemDistance;
        if (isPositionInRange(i2) && (calculateItemDistance = calculateItemDistance(i2)) != 0) {
            abortFinishScroll();
            if (z) {
                this.mScroller.startScroll(0, this.mScrollOffsetY, 0, calculateItemDistance, i3 > 0 ? i3 : 250);
                invalidateIfYChanged();
                ViewCompat.postOnAnimation(this, this);
                return;
            }
            doScroll(calculateItemDistance);
            this.mSelectedItemPosition = i2;
            OnItemSelectedListener<T> onItemSelectedListener = this.mOnItemSelectedListener;
            if (onItemSelectedListener != null) {
                onItemSelectedListener.onItemSelected(this, this.mDataList.get(i2), this.mSelectedItemPosition);
            }
            onItemSelected(this.mDataList.get(this.mSelectedItemPosition), this.mSelectedItemPosition);
            OnWheelChangedListener onWheelChangedListener = this.mOnWheelChangedListener;
            if (onWheelChangedListener != null) {
                onWheelChangedListener.onWheelSelected(this.mSelectedItemPosition);
            }
            onWheelSelected(this.mSelectedItemPosition);
            invalidateIfYChanged();
        }
    }

    private int calculateItemDistance(int i2) {
        return (i2 * this.mItemHeight) - this.mScrollOffsetY;
    }

    public boolean isPositionInRange(int i2) {
        return i2 >= 0 && i2 < this.mDataList.size();
    }

    public boolean isShowDivider() {
        return this.isShowDivider;
    }

    public void setShowDivider(boolean z) {
        if (this.isShowDivider == z) {
            return;
        }
        this.isShowDivider = z;
        invalidate();
    }

    public int getDividerColor() {
        return this.mDividerColor;
    }

    public void setDividerColorRes(int i2) {
        setDividerColor(ContextCompat.getColor(getContext(), i2));
    }

    public void setDividerColor(int i2) {
        if (this.mDividerColor == i2) {
            return;
        }
        this.mDividerColor = i2;
        invalidate();
    }

    public float getDividerHeight() {
        return this.mDividerSize;
    }

    public void setDividerHeight(float f2) {
        setDividerHeight(f2, false);
    }

    public void setDividerHeight(float f2, boolean z) {
        float f3 = this.mDividerSize;
        if (z) {
            f2 = dp2px(f2);
        }
        this.mDividerSize = f2;
        if (f3 == f2) {
            return;
        }
        invalidate();
    }

    public int getDividerType() {
        return this.mDividerType;
    }

    public void setDividerType(int i2) {
        if (this.mDividerType == i2) {
            return;
        }
        this.mDividerType = i2;
        invalidate();
    }

    public float getDividerPaddingForWrap() {
        return this.mDividerPaddingForWrap;
    }

    public void setDividerPaddingForWrap(float f2) {
        setDividerPaddingForWrap(f2, false);
    }

    public void setDividerPaddingForWrap(float f2, boolean z) {
        float f3 = this.mDividerPaddingForWrap;
        if (z) {
            f2 = dp2px(f2);
        }
        this.mDividerPaddingForWrap = f2;
        if (f3 == f2) {
            return;
        }
        invalidate();
    }

    public Paint.Cap getDividerCap() {
        return this.mDividerCap;
    }

    public void setDividerCap(Paint.Cap cap) {
        if (this.mDividerCap == cap) {
            return;
        }
        this.mDividerCap = cap;
        invalidate();
    }

    public boolean isDrawSelectedRect() {
        return this.isDrawSelectedRect;
    }

    public void setDrawSelectedRect(boolean z) {
        this.isDrawSelectedRect = z;
        invalidate();
    }

    public int getSelectedRectColor() {
        return this.mSelectedRectColor;
    }

    public void setSelectedRectColorRes(int i2) {
        setSelectedRectColor(ContextCompat.getColor(getContext(), i2));
    }

    public void setSelectedRectColor(int i2) {
        this.mSelectedRectColor = i2;
        invalidate();
    }

    public boolean isCurved() {
        return this.isCurved;
    }

    public void setCurved(boolean z) {
        if (this.isCurved == z) {
            return;
        }
        this.isCurved = z;
        calculateTextSize();
        requestLayout();
        invalidate();
    }

    public int getCurvedArcDirection() {
        return this.mCurvedArcDirection;
    }

    public void setCurvedArcDirection(int i2) {
        if (this.mCurvedArcDirection == i2) {
            return;
        }
        this.mCurvedArcDirection = i2;
        invalidate();
    }

    public float getCurvedArcDirectionFactor() {
        return this.mCurvedArcDirectionFactor;
    }

    public void setCurvedArcDirectionFactor(float f2) {
        if (this.mCurvedArcDirectionFactor == f2) {
            return;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        this.mCurvedArcDirectionFactor = f2;
        invalidate();
    }

    public float getRefractRatio() {
        return this.mRefractRatio;
    }

    public void setRefractRatio(float f2) {
        float f3 = this.mRefractRatio;
        this.mRefractRatio = f2;
        if (f2 > 1.0f) {
            this.mRefractRatio = 1.0f;
        } else if (f2 < 0.0f) {
            this.mRefractRatio = 1.0f;
        }
        if (f3 == this.mRefractRatio) {
            return;
        }
        invalidate();
    }

    @Deprecated
    public float getCurvedRefractRatio() {
        return this.mRefractRatio;
    }

    @Deprecated
    public void setCurvedRefractRatio(float f2) {
        setRefractRatio(f2);
    }

    public OnItemSelectedListener<T> getOnItemSelectedListener() {
        return this.mOnItemSelectedListener;
    }

    public void setOnItemSelectedListener(OnItemSelectedListener<T> onItemSelectedListener) {
        this.mOnItemSelectedListener = onItemSelectedListener;
    }

    public OnWheelChangedListener getOnWheelChangedListener() {
        return this.mOnWheelChangedListener;
    }

    public void setOnWheelChangedListener(OnWheelChangedListener onWheelChangedListener) {
        this.mOnWheelChangedListener = onWheelChangedListener;
    }

    protected static float dp2px(float f2) {
        return TypedValue.applyDimension(1, f2, Resources.getSystem().getDisplayMetrics());
    }

    protected static float sp2px(float f2) {
        return TypedValue.applyDimension(2, f2, Resources.getSystem().getDisplayMetrics());
    }

    private static class SoundHelper {
        private float mPlayVolume;
        private int mSoundId;
        private SoundPool mSoundPool = new SoundPool.Builder().build();

        private SoundHelper() {
        }

        static SoundHelper obtain() {
            return new SoundHelper();
        }

        void load(Context context, int i2) {
            SoundPool soundPool = this.mSoundPool;
            if (soundPool != null) {
                this.mSoundId = soundPool.load(context, i2, 1);
            }
        }

        void setPlayVolume(float f2) {
            this.mPlayVolume = f2;
        }

        float getPlayVolume() {
            return this.mPlayVolume;
        }

        void playSoundEffect() {
            int i2;
            SoundPool soundPool = this.mSoundPool;
            if (soundPool == null || (i2 = this.mSoundId) == 0) {
                return;
            }
            float f2 = this.mPlayVolume;
            soundPool.play(i2, f2, f2, 1, 0, 1.0f);
        }

        void release() {
            SoundPool soundPool = this.mSoundPool;
            if (soundPool != null) {
                soundPool.release();
                this.mSoundPool = null;
            }
        }
    }
}
