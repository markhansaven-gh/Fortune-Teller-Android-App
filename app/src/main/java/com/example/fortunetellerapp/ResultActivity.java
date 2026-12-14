package com.example.fortunetellerapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.concurrent.ThreadLocalRandom;

public class ResultActivity extends ReadingActivity {
    private static final String STATE_SELECTED_CARD = "selectedCard";
    private static final Card[] DECK = {
            new Card(R.drawable.watercolor_sun, R.string.card_sun_title,
                    R.string.card_sun_message, R.string.card_sun_art),
            new Card(R.drawable.watercolor_clouds, R.string.card_clouds_title,
                    R.string.card_clouds_message, R.string.card_clouds_art),
            new Card(R.drawable.watercolor_passion, R.string.card_passion_title,
                    R.string.card_passion_message, R.string.card_passion_art),
            new Card(R.drawable.watercolor_moon, R.string.card_moon_title,
                    R.string.card_moon_message, R.string.card_moon_art),
            new Card(R.drawable.watercolor_star, R.string.card_star_title,
                    R.string.card_star_message, R.string.card_star_art),
            new Card(R.drawable.watercolor_key, R.string.card_key_title,
                    R.string.card_key_message, R.string.card_key_art),
            new Card(R.drawable.watercolor_seed, R.string.card_seed_title,
                    R.string.card_seed_message, R.string.card_seed_art),
            new Card(R.drawable.watercolor_wave, R.string.card_wave_title,
                    R.string.card_wave_message, R.string.card_wave_art)
    };

    private int selectedCardIndex;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setReadingContent(R.layout.activity_result);

        selectedCardIndex = savedInstanceState == null
                ? ThreadLocalRandom.current().nextInt(DECK.length)
                : savedInstanceState.getInt(STATE_SELECTED_CARD);
        Card card = DECK[selectedCardIndex];

        TextView question = findViewById(R.id.repeated_question);
        question.setText(getIntent().getStringExtra(MainActivity.EXTRA_QUESTION));

        ImageView artwork = findViewById(R.id.fortune_image);
        artwork.setImageResource(card.artwork);
        artwork.setContentDescription(getString(R.string.art_description,
                getString(card.artworkDescription)));

        TextView title = findViewById(R.id.card_name);
        title.setText(card.title);

        TextView message = findViewById(R.id.card_description);
        message.setText(card.message);

        findViewById(R.id.another_question_button).setOnClickListener(view -> finish());
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_SELECTED_CARD, selectedCardIndex);
    }
}
