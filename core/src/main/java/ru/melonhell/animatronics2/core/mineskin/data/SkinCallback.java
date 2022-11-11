package ru.melonhell.animatronics2.core.mineskin.data;

@Deprecated
public interface SkinCallback {

	void done(Skin skin);

	default void waiting(long delay) {
	}

	default void uploading() {
	}

	default void error(String errorMessage) {
	}

	default void exception(Exception exception) {
	}

	default void parseException(Exception exception, String body) {
	}

}
