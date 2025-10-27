package com.syntecx.pooledin.Activities.IntroSlider;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.syntecx.pooledin.R;

import pl.droidsonroids.gif.GifImageView;

/**
 * Created by Faizan.
 */
public class SliderApater extends PagerAdapter {

    Context context;
    LayoutInflater layoutInflater;

    public SliderApater(Context context) {
        this.context = context;
    }


    public int[] slide_images = {
            R.drawable.slider_one,
            R.drawable.slider_two,
            R.drawable.slider_three,
    };

    public String[] slide_headings = {
            "Facing Financial Stress?",
            "Look no further!",
            "Why wait!",
    };

    public String[] slide_descriptions = {
            "Is there an urgent financial need? Want money before the end of this month?",
            "PooledIn salary advance is Riba-Free and Shariah compliant",
            "Register within minutes and get instant access to your earned salary anytime",
    };


    @Override
    public int getCount() {
        return slide_headings.length;
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object o) {
        return view == (LinearLayout) o;
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {

        layoutInflater = (LayoutInflater) context.getSystemService(context.LAYOUT_INFLATER_SERVICE);
        View view = layoutInflater.inflate(R.layout.slide_layout, container, false);

        ImageView sliderImageView = (ImageView) view.findViewById(R.id.sliderImageView);

        TextView sliderHeading = (TextView) view.findViewById(R.id.sliderHeading);
        TextView sliderDesc = (TextView) view.findViewById(R.id.sliderDesc);


        sliderImageView.setImageResource(slide_images[position]);
        sliderHeading.setText(slide_headings[position]);
        sliderDesc.setText(slide_descriptions[position]);

        container.addView(view);
        return view;


    }


    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        container.removeView((LinearLayout) object);
    }


}
