package com.example.fortunetellerapp;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;

final class Card {
    @DrawableRes final int artwork;
    @StringRes final int title;
    @StringRes final int message;
    @StringRes final int artworkDescription;

    Card(@DrawableRes int artwork, @StringRes int title,
         @StringRes int message, @StringRes int artworkDescription) {
        this.artwork = artwork;
        this.title = title;
        this.message = message;
        this.artworkDescription = artworkDescription;
    }
}
