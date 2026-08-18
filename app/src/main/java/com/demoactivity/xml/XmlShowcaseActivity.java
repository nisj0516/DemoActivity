package com.demoactivity.xml;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;

import com.demoactivity.R;
import com.demoactivity.databinding.ActivityXmlShowcaseBinding;

/**
 * Java + XML 动效演示，覆盖 tween、ObjectAnimator 与 AnimatedVectorDrawable。
 * 灵感来自 daimajia/AndroidViewAnimations 的常用入场效果。
 */
public class XmlShowcaseActivity extends AppCompatActivity {

    private ActivityXmlShowcaseBinding binding;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityXmlShowcaseBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        XmlAnimationBinder.bind(binding);
    }

    public static final class XmlAnimationBinder {
        private XmlAnimationBinder() {}

        public static void bind(ActivityXmlShowcaseBinding binding) {
            View card = binding.stageCard;
            ImageView avdView = binding.avdView;

            binding.btnBounce.setOnClickListener(v -> playTween(card, avdView, R.anim.bounce_in));
            binding.btnShake.setOnClickListener(v -> playTween(card, avdView, R.anim.shake));
            binding.btnFade.setOnClickListener(v -> playTween(card, avdView, R.anim.fade_in));
            binding.btnRotate.setOnClickListener(v -> playTween(card, avdView, R.anim.rotate_in));
            binding.btnSlide.setOnClickListener(v -> playTween(card, avdView, R.anim.slide_up));
            binding.btnAvd.setOnClickListener(v -> playAvd(card, avdView));
        }

        private static void playTween(View card, ImageView avdView, int animRes) {
            avdView.setVisibility(View.GONE);
            card.setVisibility(View.VISIBLE);
            card.startAnimation(AnimationUtils.loadAnimation(card.getContext(), animRes));
        }

        private static void playAvd(View card, ImageView avdView) {
            card.setVisibility(View.GONE);
            avdView.setVisibility(View.VISIBLE);
            Drawable drawable = AnimatedVectorDrawableCompat.create(
                    avdView.getContext(),
                    R.drawable.avd_play_pause
            );
            avdView.setImageDrawable(drawable);
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            }
        }
    }
}
