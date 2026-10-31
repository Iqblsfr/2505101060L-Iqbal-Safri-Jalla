package com.example.modul_02;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.GridView;

public class ImageAdapter extends BaseAdapter {

    private Context mContext;

    // Constructor untuk menyimpan Context
    public ImageAdapter(Context c) {
        mContext = c;
    }

    // 1. Mengembalikan jumlah total item di array
    @Override
    public int getCount() {
        return mThumbIds.length;
    }

    // 2. Mengembalikan objek item pada posisi tertentu
    @Override
    public Object getItem(int position) {
        return mThumbIds[position];
    }

    // 3. Mengembalikan ID baris item (biasanya cukup posisinya)
    @Override
    public long getItemId(int position) {
        return position;
    }

    // 4. Membuat dan mengatur tampilan (ImageView) untuk setiap item
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ImageView imageView;
        if (convertView == null) {
            imageView = new ImageView(mContext);
            // mengatur ukuran gambar jika diperlukan
            imageView.setLayoutParams(new GridView.LayoutParams(250, 250));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setPadding(8, 8, 8, 8);
        } else {
            imageView = (ImageView) convertView;
        }

        imageView.setImageResource(mThumbIds[position]);
        return imageView;
    }

    // Array gambar Anda
    public Integer[] mThumbIds = {
            R.drawable.pic_1, R.drawable.pic_2,
            R.drawable.pic_3, R.drawable.pic_4,
            R.drawable.pic_5, R.drawable.pic_6,
            R.drawable.pic_7, R.drawable.pic_8,
            R.drawable.pic_9, R.drawable.pic_10,
            R.drawable.pic_11, R.drawable.pic_12
    };
}