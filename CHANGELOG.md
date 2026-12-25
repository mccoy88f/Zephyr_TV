# Changelog

Zephyr TV shows the section for its own version in **Zephyr TV settings → Updates** after an update.
The build stops if `versionName` has no section here.

Write every entry in ASD-STE100 Simplified Technical English:

- Write one idea in each sentence. Use 20 words or fewer in each sentence.
- Use the active voice and the present tense.
- Write instructions as commands: "Select **Updates**", not "**Updates** can be selected".
- Use one word for one thing. Use the names that Zephyr TV shows on the screen.
- Start each entry with "- ". Zephyr TV shows each entry as one item. It removes `**` marks.

Put changes that are not released under `## Unreleased`. Rename that heading to the version number when you release.

## Unreleased

- The Home button works on Fire TV. When Amazon's home screen appears, Zephyr TV opens over it.
- **Set up Home button** first shows which device you have. Then it shows only the steps for that device.
- Setup first tries the steps without ADB. Then it tries ADB from the TV itself, without a computer.
- On Android 13 and later, setup shows how to select **Allow restricted settings**.

## 4.9.0

- Sync now includes extensions and Nuvio plugins: which ones, their order, on or off, 18+ and their settings.
- A TV that syncs installs the extensions and plugin repositories that it does not have. It removes the ones that another TV removed.
- An add-on, extension or plugin repository marked 18+ on the account stays 18+ on every TV.
- Sync also includes the data that extensions and plugins keep, for example a sign-in. Trakt stays separate for each user.
- A backup now includes the **Torrent engine** settings and the subtitle language. After a restore, Zephyr TV gives the settings to the engine.

## 4.8.0

- Select a film or series in Continue Playing to resume it directly. Hold OK and select **Details** to open its page.

## 4.7.10

- OK on a film or series in Continue Playing opens its page. Before, it started the player at season 1 episode 1.

## 4.7.9

- Hold OK on a film or series in Continue Playing to see **Details** in the menu.

## 4.7.8

- Plugin rows with a logo keep their name and show one switch when selected. Before, selecting one hid the name and showed two switches.

## 4.7.7

- Press OK while a stream plays to pause it and open the banner with Play selected. Play/Pause is now the first button.
- Spotlight tries again automatically when the TV comes online or syncs its clock after boot.
- Large Nuvio plugins pass through cache files instead of Binder memory, so parallel catalog and stream calls do not fail.

## 4.7.6

- When a stream has video tracks that this device cannot decode, the player shows a message on screen. Before, it showed a black screen with only audio.

## 4.7.5

- The phone remote moves between the rows in the player's lists. Up and Down reach each stream, audio track, subtitle and device in **Send to**. Before, those keys did nothing there.

## 4.7.4

- After you clear the cache of Zephyr TV in the Android settings, the posters and pictures download again. Before, the cards showed only a colour and the title until Zephyr TV started again.

## 4.7.3

- **Films and series → Content catalog →** a catalog **→ Turn off TMDB** shows the posters, names and descriptions of that catalog as the add-on gives them. TMDB does not replace them.
- The option works only with TMDB on: its key set and **Complete with TMDB** on. Otherwise it is off and tells you why.

## 4.7.2

- On a phone or tablet, Spotlight stops on its title when you scroll down to the rows. Before, it went on changing the title and the picture behind the rows. Scroll back up and it goes on.

## 4.7.1

- **Zephyr TV Receiver** works on Hisense TVs with VIDAA. The TV opens it from the site as an app of its own. To add it, read docs/receiver.md on GitHub.
- On VIDAA, streams that need their own headers cannot play. **Send to** tells you, so you can pick another stream.
- **Zephyr TV Receiver** works on Samsung TVs with Tizen too. Add it in TizenBrew with **Add GitHub Module** and `mccoy88f/Zephyr_TV`. Through TizenBrew, streams that need their own headers play too.
- The Receiver is in the nine languages of Zephyr TV.

## 4.7.0

- **Zephyr TV Receiver** is a new app for LG TVs with webOS. It plays what Zephyr TV sends it with **Send to**. Download `ZephyrTVReceiver.ipk` from the release.
- Install it with Homebrew Channel or with the Developer Mode of the TV. At the first start, link it to your Zephyr TV account with the code or the QR code.
- The LG TV shows in **Send to** with the other devices. It plays web streams: MP4, MKV, HLS and DASH. Its player looks like the player of Zephyr TV.
- Streams that need their own headers play through a small proxy in the app.
- Torrents and downloaded files cannot go to the LG TV. **Send to** tells you.

## 4.6.0

- **Send to** in the player sends the film or episode to another device of your Zephyr TV account. The other device plays it from the same point.
- The list shows the devices of the account that have Zephyr TV open. Select one: the film pauses here.
- The other device shows what comes, from which device, for 5 seconds. Select **Watch now** to start at once, or **Cancel**. If you do nothing, it starts.
- It plays the same stream. If that stream does not play there, the device looks for the other streams. A downloaded file is not sent: the other device uses the streams.
- **Send to** shows only when the device is linked to a Zephyr TV account.

## 4.5.2

- In **Pick a stream**, the group of your **Preferred quality** is open at first. If there is no stream in that quality, the best quality below it opens.
- The boxes of the quality groups use the colours of the theme. In **Glass**, they are panes of glass.
- **Films** and **Series** show their pictures one time when they open. They do not load the pictures again two or three times.

## 4.5.1

- In **Pick a stream** and in the list of streams to download, each quality is a group that opens and closes. Only the highest quality is open at first. Select the box of a group to open or close it. Its arrow points up when it is open and down when it is closed.
- The first line of a stream does not start with the name of its source any more. The second line shows the source.

## 4.5.0

- Zephyr TV plays torrent streams from add-ons. It needs **Zephyr Torrent**, the torrent engine. Install it in **Settings → Films and series → Torrent engine**.
- Zephyr Torrent is a separate app of about 12 MB. Zephyr TV installs it, updates it and uninstalls it.
- Zephyr TV starts the engine when it opens, and when a title has torrent streams.
- **Torrent engine** shows a **Status** row: red, yellow or green. When the engine does not answer, the row tells why.
- The list of streams shows the seeders of a torrent stream. At the same quality, the torrent with the most seeders is at the top of the torrents.
- While the engine downloads, the player waits for the torrent. The banner shows the peers and the speed on the audio and subtitles line.
- If a torrent stops, for example because the device is full, the player tells you.
- The torrent cache is 4 GB by default. **Torrent engine** shows the space it uses, and **Empty the cache** deletes it.
- **Keep the torrents watched** downloads the torrent you watch into the download folder. It then shows in **Downloads**.
- **Download** also takes torrent streams. The row shows the percent, the peers and the speed.
- The engine does not seed. It sends only while it downloads, up to the **Upload limit** (10 KB/s by default).
- The settings have new sections: **Home screen**, **Look**, **Films and series**, **TV & EPG**, **Extra features**, **Account and privacy** and **System**.
- A row with more than two values shows its value with an arrow. Select it to see all the values. On the remote, ◀ ▶ change the value on the row.
- Some rows show a short help text under their name. When you touch a switch, the page stays where it was.
- **Films and series → Playback → Picture shape** sets how the player fills the screen: **Fit**, **Fill** or **Stretch**.
- **Update** on an add-on, a plugin, an extension or the torrent engine first shows the version that is available. Select it again to update.
- Long lines in the player and in **Downloads** scroll without starting again. The **Downloads** window does not get wider for a long name.
- Zephyr TV does not stop any more when a title has many streams.

## 4.3.0-beta.10

- In **Downloads**, a long name scrolls always, also on a touch screen and on a TV with its animations turned off.
- A torrent download shows its peers and speed next to the percent. If it stops, the row tells why.
- A torrent download starts at once. Before, it could wait behind other torrents in the engine.
- Update the engine in **Settings → Films and series → Torrent engine**.

## 4.3.0-beta.9

- In the player, the stream line and the audio and subtitles line scroll without starting again. Before, they started again when the time or the speed changed.
- In **Downloads**, a long name scrolls in its row. The window does not get wider any more.
- **Pick a stream** and the download list show the streams of each source together. Before, the list was built again for each source, and the row with the focus started its scroll again.
- A torrent downloaded before, and finished or deleted since, downloads again.
- Update the engine in **Settings → Films and series → Torrent engine**.

## 4.3.0-beta.8

- **Torrent engine → Upload limit** sets what the device sends while it downloads: from 10 KB/s (the default) to no limit. It sends nothing when it does not download.
- Update the engine in **Settings → Films and series → Torrent engine**.

## 4.3.0-beta.7

- The settings have new sections: **Home screen**, **Look**, **Films and series**, **TV & EPG**, **Extra features**, **Account and privacy** and **System**. Each section opens smaller pages.
- A row with more than two values shows its value with an arrow. Select it to see all the values, with ✓ on the current one. On the remote, ◀ ▶ change the value on the row.
- Some rows show a short help text under their name.
- When you touch a switch, the page stays where it was.
- **Films and series → Playback → Picture shape** sets how the player fills the screen: **Fit**, **Fill** or **Stretch**.
- **Update** on an add-on, a plugin, an extension or the torrent engine first shows the version that is available. Select it again to update.
- In the player, the stream line does not start its scroll again every second.
- The torrent cache is 4 GB by default. A film larger than the cache or the free space downloads only around the part that plays.
- **Torrent engine** shows how much space the cache uses, and **Empty the cache** deletes it.
- If a torrent stops because the device is full, the player tells you.
- **Keep the torrents watched** downloads the torrent you watch into the download folder. It then shows in **Downloads**.
- The torrent engine does not seed any more. It sends at most 10 KB/s, and only while it downloads.
- Update the engine in **Settings → Films and series → Torrent engine**.

## 4.3.0-beta.6

- The list of streams shows the seeders of a torrent stream on the second line again, when the add-on gives them.
- At the same quality, the torrent with the most seeders is at the top of the torrents.
- A torrent stream does not lose its peers any more while it plays. Before, the speed went to zero after a few minutes, also with many seeders.
- In the player, the peers and the speed of a torrent show on the audio and subtitles line.
- The stream line in the player does not start its scroll again every second. Now you can read all of it.
- Update the engine in **Settings → Content → Torrent engine**.

## 4.3.0-beta.5

- A torrent stream does not stop any more after 30 seconds while it loads. Before, the player said that no stream was available, but the engine still downloaded.
- While the engine downloads, the player waits for the torrent. It tries the next stream only when nothing comes for 2 minutes.
- During playback, the banner shows the peers, the speed and how much is ready next to the stream.

## 4.3.0-beta.4

- Zephyr TV starts the torrent engine when it opens. It also starts it when a title has torrent streams. The engine then finds peers sooner.
- If a TV does not let Zephyr TV start the engine, Zephyr TV opens the engine for a moment. Then it asks again.
- When the engine does not answer, the **Status** row tells why.
- In **Torrent engine**, **Cache size** and **Keep the cache after playing** change again with a touch. The page stays where it was. Before, it went back to the top.
- Update the engine in **Settings → Content → Torrent engine**.

## 4.3.0-beta.3

- **Torrent engine** shows a **Status** row with a coloured dot. Red: the engine does not answer. Yellow: it connects to the network. Green: it is connected.
- The list of streams does not show the seeders any more.
- Zephyr TV does not stop any more when a title has many streams. Before, on slower TVs, it stopped while it put more than 100 streams in order.

## 4.3.0-beta.2

- The torrent engine answers Zephyr TV on all TVs. Before, on some TVs it refused all requests. The engine options did not change and torrent streams did not play.
- Update the engine in **Settings → Content → Torrent engine**.
- The list of streams shows the seeders of a torrent stream on the second line, when the add-on gives them.

## 4.3.0-beta.1

- Zephyr TV plays torrent streams from add-ons. It needs **Zephyr Torrent**, the torrent engine. Install it in **Settings → Content → Torrent engine**.
- Zephyr Torrent is a separate app of about 12 MB. Zephyr TV installs it, updates it and uninstalls it.
- Without the engine, torrent streams do not show. The list of streams tells how many need the engine.
- A torrent stream starts after the engine finds peers. While it loads, the screen shows the peers, the speed and how much is ready.
- The banner shows the peers and the speed next to the stream. If a torrent has no peers, the player tries the next stream.
- At the same quality, the player tries direct links before torrents, because they start sooner.
- **Download** also takes torrent streams. The engine downloads the full file into the download folder and shows a notification.
- The engine keeps a cache of 2 GB. It deletes the cache when you close the film. Change the size in **Torrent engine**.
- With torrents, other peers see the address of the TV. **WARP** also covers the engine.

## 4.2.1

- Zephyr TV does not disconnect Trakt by itself any more. Before, a refresh of the access that failed for a moment, or the sync and the player saving the account at the same time, disconnected it. Now Zephyr TV disconnects Trakt only when Trakt says that the access is no longer valid.
- When a user has Trakt on another TV of the same Zephyr TV account, this TV asks one time to connect Trakt here too. Scan the QR code with your phone. The account keeps only the Trakt name, never the keys.
- The downloads window is called **Downloads**. It is smaller: it shows up to four downloads, and you scroll to see the others.
- The folder of Zephyr TV for downloads is called **Zephyr TV folder**.
- The downloads window has no **Close** any more. Press Back to close it.

## 4.2.0

- When a film or an episode is downloaded, a **Download** icon shows after **Search** at the top right. A red dot on it shows that a download is in progress.
- Select the **Download** icon to see all downloads, with their progress. Select a download to open its page, where you can play or delete it. Select the bin to delete it.
- At the bottom of the window, **Delete all** deletes all downloads. Press it two times. **Close** closes the window.
- The card of a downloaded film or episode shows a blue download icon, as a watched one shows a blue ✓. A red dot on it shows that it is downloading.
- The progress of a download updates every second, on its page and on the home screen.
- The search filters have **Only downloaded items**. It is off by default. When it is on, the search shows only the films and series that you downloaded.

## 4.1.0

- **Zephyr TV settings → System → Remote behavior** holds **Set up Home button**, **Home button**, **Direct remote keys** and **Default launcher**.
- **Direct remote keys** sends the remote keys straight to the TV. Use it when the remote is slow. Home can show Google TV for a moment.
- **Wallpaper motion** turns the slow movement of the wallpaper on or off. The movement stops after 2 minutes without a key press.
- **Continue Playing** shows or hides the Play queue tile at the start of the apps row.
- The home screen uses much less processor time. The remote responds faster on small TVs.
- The apps row no longer moves while the rows below it load.
- After a force-stop or an update, Zephyr TV turns the **Home button** on again. It stays off when you turn it off.
- The page of a film or an episode has a **Download** button before the apps. Select it, then select a stream. The TV saves the file.
- When the download is complete, select **Download** again to play or delete it. Live TV, channels, events and radio do not have **Download**.
- A downloaded film or episode plays from its file first. **Watch** shows **Downloaded file**, and the list of streams shows the file at the top. If the file does not play, Zephyr TV uses the other streams.
- On a phone or tablet, **Share** asks if you want to share the link or the file when the title is downloaded.
- **Zephyr TV settings → Content → Download folder** sets where the files go: the folder of Zephyr TV, **Download**, **Movies** or a drive. The page shows where to find the files.

## 4.0.4

- When the user is connected to Trakt, the **Play queue** shows **Series to finish**, with the next episode of each, and **Films to finish**, with how far you got. They come from Trakt.

## 4.0.3

- **Connect Trakt** waits for you to scan the QR code. Before, it said that the code had expired after a few seconds, and the TV did not connect.

## 4.0.2

- The icons at the top right have the same shadow as the clock and Spotlight. They are easy to see on any wallpaper.
- **Connect Trakt** no longer closes Zephyr TV. Its address had become too long for the QR code.

## 4.0.1

- When Spotlight folds away, a space stays between the favourites row and the top bar with the weather.
- The player does not show the year of a film or series.
- The star of a rating is red under 6, yellow from 6 to 7.9 and green from 8. This is so on the cards, on the title pages and in Spotlight.
- On a title's page, **Watch trailer** is a row with the YouTube icon, as **Mark as watched** is.
- The ✓ of a watched title is blue. The ✓ of the option chosen in Settings keeps the colour of the text.

## 4.0.0

- When you link a TV to an account that already has a configuration, select what to do: **Use the cloud configuration**, **Use this TV's configuration**, **Merge**, or **Cancel and leave**. Merge keeps the main user of the account and adds all other users of the TV. It also keeps the add-ons of both.
- On a phone or tablet, the pages that show a QR code to link the TV or to sign in to Trakt also show **Open link**. Select it to continue in the browser of the same device.
- Zephyr TV 4.0 has a website: ztv.mccoy88f.link. It has the downloads, the extensions catalogue and your Zephyr TV account.
- **Zephyr TV account** links your TVs. Sync keeps the users, the avatars, the settings, the add-ons and what each user watched the same on all of them. At the first start, select **Local account** or **Zephyr TV account**.
- **Zephyr TV catalogue** in **Extensions** shows the extensions that are reviewed on the site.
- **Users** have avatars by DiceBear. The **Users** button opens a small menu with the users side by side.
- **Spotlight** folds away when you go down to the rows. The background under the rows turns soft.
- Zephyr TV has one PIN for everything: the layout lock, the 18+ lock and remote access. A backup never keeps the PIN or the Trakt keys.
- **Remote access** lets a phone on your home network change settings, use a remote and save a backup.
- The TV guide is on by default. Select **Settings → TV → Reorder channels** to put the channels in your order.
- The player plays Blu-ray files with their sound, Dolby Vision profile 7 in HDR10, and subtitles from subtitles add-ons. **Match the frame rate** plays films at their own frame rate.
- Trakt's sign-in goes through ztv.mccoy88f.link with PKCE. Shared links show the title's poster.
- Zephyr TV is in English, Italian, Spanish, French, German, Portuguese (Brazil), Catalan, Chinese (Simplified) and Hindi.
- The betas' notes below tell every change of 4.0 in detail.

## 4.0.0-beta.25

- The app icon and the banner show "TV" larger, as the tiles show their names.
- On a phone or tablet, the background behind the rows now fades in when you scroll the home screen up, as on a TV.

## 4.0.0-beta.24

- **Zephyr TV account** links the TV to your account on ztv.mccoy88f.link. Select **Zephyr TV settings → System → Zephyr TV account**. Scan the QR code or type the code on the site. To unlink the TV, use the TV or the site.
- **Zephyr TV catalogue** shows the extensions that are reviewed on ztv.mccoy88f.link. Select **Extensions → Zephyr TV catalogue**, then select an extension to install it.
- At the first start, select **Local account** or **Zephyr TV account**. A local account needs no sign-up and does not sync.
- **Sync** keeps your TVs the same when they use one Zephyr TV account. It syncs the users and their avatars, the settings and the add-ons, and what each user watched. The PIN, the locks, the order of the apps and the extensions stay on each TV.
- Select **Zephyr TV settings → System → Zephyr TV account → Sync now** to sync at once.
- **Users → Settings → Sync** shows if sync is on. Sync belongs to the main user (the first user) and syncs all users of the TV. Only the main user can turn it on or off. The main user is the first user of the account too.

## 4.0.0-beta.23

- Shared links go to ztv.mccoy88f.link. A chat shows the title's poster, name and plot as the link's preview.
- Zephyr TV opens the links of the site, and the older links too.
- Trakt's sign-in goes through ztv.mccoy88f.link with PKCE: the TV gets its keys from Trakt itself, and refreshes them itself. Until the site is up, it goes through the older site.

## 4.0.0-beta.22

- Going down from the apps row with the arrows, the page moves once, after Spotlight folds away. Before, it went up and then down again.

## 4.0.0-beta.21

- The Zephyr TV icon has transparent corners. Before, they were white on dark or coloured backgrounds.

## 4.0.0-beta.20

- **Share** on a title's page sends its poster with the link. The chat shows the poster.
- When Spotlight folds away, the apps row goes up under the top bar. It folds on phones too, with the arrows.
- Moving along a row with the arrows no longer moves the page up and down.
- A backup tells which users had a Trakt account, but never its keys. After a restore, each of them signs in to Trakt again with a code, as the PIN is chosen again. Select **Skip** to do it later.

## 4.0.0-beta.19

- Back from **Users → Settings** goes to the users menu, not to the old list of users.

## 4.0.0-beta.18

- The titles of the cards in the rows are larger and bolder.
- A film's or series' rating shows as a tag in the top right corner of its card.

## 4.0.0-beta.17

- When an update is found, **Settings → System → Updates** shows what's new in it, under **Install**.
- In the Glass theme, the icon of the first settings row can be read as soon as Settings opens.
- In the **Users** menu the users are in the middle. Hold OK on a user to open their settings.
- **Users → Settings** shows each user's avatar before the name. On a user's page, **Avatar** comes before **Rename**.
- **Avatar** shows every style first, each with an example and its name. Pick a style, then an avatar of it.
- When you go down past the apps row, Spotlight folds away and stops on its title. The background under the apps turns soft, so the cards read better. Go back up and Spotlight opens again on the same title.

## 4.0.0-beta.16

- The **Users** button opens a small menu under it, as **TV inputs** does. It shows the users side by side, with their avatars.
- Select **Users → Settings →** a user **→ Avatar** to give the user an avatar by DiceBear. The top bar shows it.
- In the Glass theme, the icons of the settings rows can be read when the row has focus.
- An add-on that is switched off shows its name in the add-ons list, not its address. Its icon is grey.
- With the stream choice on automatic, hold OK on **Watch** to pick a stream from the list.
- A TV channel's page shows its logo smaller in the middle, not across the screen.

## 4.0.0-beta.15

- The mpv player is removed. The built-in player plays the streams. If you installed Zephyr MPV, uninstall it in the Android settings.
- On the phone, the search page and the other pages that remote access opens have the bar at the bottom.
- In the search, press ◀ at the start of the words to go to the microphone. Press ▶ at the end to go to the cross.
- 4K films in Dolby Vision profile 7 play in HDR10 on a TV without Dolby Vision. Before, they did not play.
- On a TV without Dolby Vision, streams that say "DV" alone are tried last. Their colours are wrong on that TV.
- Subtitles from subtitles add-ons (for example OpenSubtitles) show in **Subtitles**, in the TV's language and in English.
- Subtitles that an add-on gives with a stream show in **Subtitles** too.
- Turn on **Match the frame rate** to play films at their own frame rate, for example 24 Hz. Pans do not judder.
- If a decoder of the TV does not start, the player tries another one.
- Disc images (.iso) and archives (.rar, .zip) do not show among the streams. No player can open them.
- Blu-ray files (.m2ts) play their LPCM sound, and the AC-3 sound inside their TrueHD tracks.

## 4.0.0-beta.14

- Select **Settings → Player mpv** to install the mpv player. It is an app of its own, so Zephyr TV stays small.
- The mpv player plays almost all files: Blu-ray discs (.m2ts), AVI, DTS-HD and TrueHD sound, ASS subtitles.
- When the built-in player cannot read a stream, the stream plays in mpv. Select **Use the mpv player** to change this.
- In mpv, press OK to pause. Press ◀ ▶ to go back or forward. Press ▲ ▼ to change the audio or the subtitles.
- If no stream plays and the mpv player is not installed, the player offers to install it.
- Blu-ray files (.m2ts) play with their DTS and DTS-HD sound in the built-in player. Before, they had no sound.
- In Blu-ray files you can go forward and back, and continue from where you stopped.

## 4.0.0-beta.12

- Zephyr TV is in German, Portuguese (Brazil), Chinese (Simplified) and Hindi.
- Spotlight and the titles can show their names in Catalan, Portuguese, Chinese and Hindi from TMDB.
- Streams in Chinese and Catalan are recognised by their names.

## 4.0.0-beta.11

- Zephyr TV is in Catalan. Thanks to oscarsanchezdm.
- Select **Settings → TV → Reorder channels** to put the channels in your order. Thanks to oscarsanchezdm.
- Hold OK on a channel card and select **Move**. Press ◀ ▶ to move it.
- Turn off **Show channel numbers** to hide the numbers on the channel cards.
- Zephyr TV finds the TV app by itself. On a Philips TV it uses the Philips app.
- Select **Settings → TV → TV app** to choose another app. Its tile shows the channels, and the add-ons' channels when they go in the TV app.
- An app that cannot open a channel shows **Rows only**. The channels then open in the TV app that Zephyr TV found.
- The TV guide is on by default. Zephyr TV uses the guide of the TV's country from iptv-epg.org, as a small compressed file.
- Select **Settings → TV → TV guide** to choose another country, an address of your own, or **Off**.
- The backup keeps the channel order and the numbers setting.

## 4.0.0-beta.10

- If the TV has a PIN, Save a backup asks for the PIN first.
- With a PIN, the saved address does not open Save a backup alone. Open it on the TV.
- Zephyr TV has one web server for the phone. Remote access and every phone page use it.
- If extensions are too large for the backup, the TV and the phone name them. Install them again from their file after a restore.
- The TV makes the backup in the background. The screen does not stop while it works.

## 4.0.0-beta.8

- The phone remote moves the player. The arrows, OK, Back and Program plus and minus reach it.
- The phone accepts only a PIN of 4 digits.
- When the TV has no PIN, Remote access turns off. The TV shows a message.
- A row on the phone opens only on the page that you see. On a new page, the phone shows that page again.
- The phone page asks the TV for one update at a time. It stops while the page is hidden or the remote is open.
- The remote on the phone shows when the TV does not answer.
- A wrong add-on address on the phone shows its own message.
- After many wrong PINs, each wait is twice as long as the one before it. The longest wait is 15 minutes.
- A PIN that you send from the phone shows on the TV. A wrong PIN shakes the boxes on the TV too.
- Press Enter on the phone to send the PIN.
- Select Remote again on the phone to close the remote. The TV stays on the same screen.
- When you choose a new PIN, the TV says that it is the PIN for everything.
- The pages for one setting on the phone use the TV theme and show the Zephyr TV logo.
- A switch on the phone shows as a switch, also when its value has the same name as On or Off.
- The backup keeps what the extensions and the Nuvio plugins save for themselves, such as a sign-in.
- The backup keeps the extensions that you installed from a file. A restore installs them again.
- Zephyr TV has one PIN for everything: the layout lock, the 18+ lock and remote access.
- If both locks had a PIN, the layout lock now uses the 18+ PIN. The TV shows a message.
- To turn on a lock or Remote access, enter the PIN. If there is no PIN, choose one.
- The PIN stays while a lock or Remote access uses it.
- The backup never keeps the PIN.
- If the TV had a PIN, the restore asks you to choose a new PIN first.
- Select **Change the PIN** in Favourites settings. Enter the PIN, then the new PIN two times.

## 4.0.0-beta.7

- Each kind of content has its own logo on its tile.
- Courses shows the Italian logo when the language is Italian.
- The arrows move down the rows of a panel.
- Program plus and Program minus change the channel in the player.

## 4.0.0-beta.6

- The phone page asks you to enter the PIN.
- The arrows move inside each row.
- The arrows move inside the details.
- The first arrow moves from Play queue.
- Program plus and minus leave the home screen as it is.
- Settings is an icon on the right of the bottom bar.
- The device name sits in the center of that bar.

## 4.0.0-beta.5

- Remote access uses the 18+ PIN.
- An existing 18+ PIN opens remote access.
- A new PIN for remote access turns the 18+ lock on.
- Select Users, Search, Settings or Remote again. The screen returns to Home.
- Program plus and Program minus change the channel.
- The remote moves the focus on a phone and on a tablet.

## 4.0.0-beta.4

- Settings names the row Show the access address.
- The phone page opens Users and Search from the buttons on the left.
- Select Settings to open settings. Select Remote to open the keys.
- The remote sends the arrows, OK, Back, Home, the volume and the channel.

## 4.0.0-beta.3

- Settings lists Remote access above Backup and restore.
- Show the address sits under Remote access.
- The phone page shows the Zephyr TV logo, the app name and the TV name.
- Open settings and Back sit at the bottom of that page.
- That page uses the TV theme and the settings icon.

## 4.0.0-beta.2

- Zephyr TV reads one page of every add-on catalog before it reads the later pages.
- A catalog that fails keeps its saved row. The other rows stay on screen.

## 4.0.0-beta.1

- In the Glass theme, the light waits until you rest on an app tile.
- When WARP is on, a local code shows a warning. A phone on your home network cannot reach the TV.
- Select the microphone in Search to say a title. Hold it for the voice assistant.
- Select the cross in the search bar to clear the words.
- Select Search under the filters.
- Nuvio plugins and installed extensions show their icon.
- Add-on TV channels play when you open them.
- A search result opens the channel page.
- The channel page shows its buttons on the right.
- In TV and EPG, Play TV channels when you open them is on. Turn it off to open the page first.
- Turn on **Remote access**. A phone on your home network can change settings.
- Set a PIN on the TV. The phone asks for this PIN.
- Select **Use remote access**. The code opens that setting.
- The screen closes when the phone saves that setting.
- Save the address. You can open every setting later without a new code.

## 3.9.0-beta.2

- A focused card grows with a soft spring, then settles.
- Hold OK for the same time on every remote. The menu opens from the moment you press.
- In the Glass theme, a light crosses a focused app tile once.
- After three crashes in five minutes, Zephyr TV turns WARP and extensions off and tells you.
- Gallery pictures drift slowly while they stay on screen.
- The home wallpaper drifts slowly. One photo still fades into the next.
- In the Glass theme, tiles and panels show the blurred photo behind them.

## 3.7.14

- YouYubeZ video and audio start on the same clock, so the first seconds do not stall.
- A seek keeps the frame you left, with a light blur, while the player bar is up.

## 3.7.13

- YouYubeZ **Visible sections** are keyword lists. Zephyr TV rereads them when you change the list.

## 3.7.12

- After YouYubeZ cookies are pasted, Zephyr TV checks them and rereads every list.

## 3.7.11

- YouYubeZ Auto is the highest pair. Every quality keeps its audio track.

## 3.7.10

- YouYubeZ player calls do not reuse YouTube cookies from an earlier page, so direct streams stay listed.

## 3.7.9

- InnerTube can send Origin, so YouYubeZ can talk to YouTube from Java.

## 3.7.8

- An app with no rows tries its catalogs again each time you open it.

## 3.7.7

- Saving YouYubeZ cookies reads its lists again. Empty lists are not kept for hours.

## 3.7.6

- YouYubeZ plays a video's own picture and sound together, not only the 360p file.

## 3.7.5

- The first settings page shows an icon at the start of each section row.
- **Videos** as a virtual app holds YouYubeZ's rows when **Virtual app** follows the system.
- An extension's **Virtual app** is **Show**, **Hide** or **Follow the system**. **Follow the system** is the default.
- An extension with no listable catalogs has no app of its own. Search still finds its titles.

## 3.7.4

- An extension's own app shows its video rows, also when they are in **Videos**.

## 3.7.3

- A video's page lists its channel as the director.

## 3.7.2

- A video's page shows **Video**, not **Movie**. It does not list a director or a cast.

## 3.7.1

- Text options (a cookie, a key, an address) open the same **Enter from your phone…** page, with a QR code. Type with the remote is a row under it.
- Search also asks extensions that only have a search catalog, such as YouYubeZ without cookies.

## 3.7.0

- The extensions standard adds libraries after 1.0. Zephyr TV downloads them at install and shows the status and the percent.
- Select **Update now** to refresh those libraries when their version changes, without a new extension package.
- **YouYubeZ** is in **Zephyr Extensions**: YouTube search and playlists. It is not affiliated with YouTube.

## 3.6.8

- Route unknown and undeclared content types to the Videos collector instead of Films.
- Show video add-on catalogs and search results in the Videos collector and search rows.

## 3.6.7

- Recommendation sections for apps and add-ons stay visible and scroll smoothly on handheld devices.
- Cards in all recommendation rows build correctly on mobile phones and tablets.

## 3.6.6

- Input fields on the device now support long and encrypted addresses up to 1 MB.
- Pasting multiline text into address fields extracts the address cleanly.

## 3.6.5

- YouTube channels show their video list directly on the channel detail page.
- YouTube external streams open correctly with YouTube for Android TV or external player apps.
- YouTube videos and channels are correctly categorized under Videos rather than Films.
- Catalog sources can now be toggled on and off directly in Content catalog settings.
- Added QR code support to add custom catalog addresses from a phone.
- Manual stream choice keeps the full-screen title page visible underneath.
- Remote navigation between left and right columns on title pages works reliably in all directions.
- Selection of the description uses the Spotlight halo visual effect.

## 3.6.4

- Adding add-ons and plugins from a phone now accepts long and encrypted addresses.
- Search without words shows popular titles from your active catalogs.
- Search tile heading displays the active catalog name when Cinemeta is not active.
- Add-ons and catalogs with turned off rows do not appear in search results.

## 3.6.3

- D-Pad navigation between the left column and right panel on title pages works reliably in all directions.
- Moving down from the bottom of the left column jumps directly to the first right-panel button.
- Manual stream choice keeps the full-screen title backdrop and details visible underneath.
- Upward navigation from the description scrolls smoothly to reveal the title logo.

## 3.6.2

- Moving right from the left column on a title's page goes to the first button at the top.
- Moving left from the right buttons goes to the title at the top of the left column.
- Upward navigation on the left column returns smoothly to the description and title.
- The description and title highlight with a soft animated halo matching Spotlight.
- Updating a films and series add-on reports content type accurately instead of zero TV channels.
- Updating a Nuvio plugin repository correctly confirms the updated plugin count.

## 3.6.1

- On a title's page, director and cast avatars show on one horizontal row with separate headings.
- Search filters include Director and Cast. Enter a name to find titles for that person.
- Select a director or cast avatar on a title's page to activate the filter and show all their titles.
- Continue Playing and Search now show the same localized artwork as the Films and Series rows.

## 3.6.0

- The page of a film, series, season, episode or TV channel is now a page over the whole screen.
- On a title's page, action buttons are on the right. Details, description, directors and cast are on the left.
- Directors and actors show round avatar pictures from TMDB. Select a director or actor to search their titles.
- In **Updates**, when you turn off **Receive betas**, Zephyr TV offers the newest non-beta release available.
- Zephyr TV installs on Android 7.0 and 7.1, for example on older boxes and on Fire TV.
- On Android 7.0, add-ons and extensions with Let's Encrypt certificates connect reliably.

## 3.6.0-beta.3

- On a title's page, action buttons are on the right. Details, expanded description, director and cast are on the left.
- Left on a button goes to the description. Right on the description goes back to the buttons.

## 3.6.0-beta.2

- The page of a film, series, season, episode or TV channel is now a page over the whole screen, not a panel at the side. The picture of the title fills the screen. On the left are its logo, what it is about and its buttons.
- A TV channel's page shows the logo of the channel large on the right.

## 3.6.0-beta.1

- Zephyr TV installs on Android 7.0 and 7.1 too, for example on older boxes and on Fire TV with Fire OS 6. Before, it needed Android 8.0.
- On Android 7, **Continue Playing** shows the films, episodes and channels that you watch in Zephyr TV. Android 7 has no Watch Next, so the cards of other apps do not show.
- On Android 7, the apps have no rows of their own (for example the Recommended row of YouTube). Other apps publish these rows only from Android 8.
- On Android 7, the apps show their normal icons in greyscale, because Android 7 has no adaptive icons.
- On Android 7, an update asks you to turn on **Unknown sources** in **Security**, one time.
- On Android 7.0, the add-ons, plugins and extensions on servers with Let's Encrypt certificates connect. Zephyr TV has the Let's Encrypt root certificates, which Android 7.0 does not have.

## 3.5.6

- New: **Visible rows**, on the page of each catalog in **Content catalog**. It lists the rows of the catalog. Turn each row on or off. A row that is off does not show under Films, TV Series or the app of the catalog.

## 3.5.5

- On the page of a film, series or episode, you can go down with the remote control to the trailer and the buttons of the apps. In 3.5.4, they did not get the focus.

## 3.5.4

- The player plays Blu-ray files (.m2ts). Before, it showed "The device can't play this format" for them.
- On a TV, the player decodes the sound formats that the TV can't decode, for example Dolby TrueHD. Before, these videos played without sound.
- In the list of streams in the player, the group "Quality not stated" is last.
- When you choose the stream yourself, the list shows the streams in groups by quality, as the player does. The group "Quality not stated" is last.
- On the page of a film, series or episode, the trailer and the buttons of the apps are at the bottom, after the other rows.

## 3.5.3

- On a phone or tablet, the ← and ✕ buttons of the side panels have their arrow and cross in the middle.
- In the Glass theme, the ← and ✕ buttons are panes of glass, as the cards are.
- In **Hide your IP (Cloudflare WARP)**, the row **VPN** is now **VPN status (any app)**. It tells whether a VPN is on, from Zephyr TV or from another app.

## 3.5.2

- While the player loads, the last line (Loading, Checking the streams…) fades in and out slowly. It stops when the video plays.
- When you skip forward or back and the video loads again, the loading screen shows with "Loading" until the video plays. Before, the picture stayed still with no sign.

## 3.5.1

- Zephyr TV opens the nuvio:// links of Nuvio too: the page of a film or series, and add-ons. The watch parties of Nuvio stay in Nuvio.

## 3.5.0

- Zephyr TV works on Android phones and tablets too. It has an icon among their apps, and it uses one APK for TVs, phones and tablets.
- With a finger, scroll the home screen up, down and to the side. Tap an app to show its rows, and tap again to open it. An app with no rows opens with one tap. Pull the home screen down to read the rows again.
- Swipe Spotlight to the side to see the title before or after. Dots show where you are.
- The side panels have ← at the top left and ✕ at the top right. A tap beside a panel closes it.
- On a phone or tablet, what a TV does with a QR code and a phone is done on the device itself: with its keyboard, its file picker and its Save dialog.
- In the player, tap for the information, double-tap a side to go back or on 10 seconds, and drag the progress bar. Swipe on the left for the brightness and on the right for the volume. Pinch to fill the screen. 🔒 locks the controls. A video goes on in a small window when you leave the player.
- On a phone or tablet, Dolby and DTS sound plays.
- At the end of an episode, the next one starts after 10 seconds.
- When you come back from the player, the page of the film or channel shows again with the focus on the row you selected.
- The page of an episode shows what that episode is about. It uses the English description of TMDB when there is none in your language.
- In the lists of streams, each stream has two lines: what it is, and its source in italics.
- New: **Hide your IP (Cloudflare WARP)**, in **Extra features**. With **WARP for Zephyr TV** on, Zephyr TV goes through the free WARP network of Cloudflare, and the other apps do not.
- New: links. **Share** on the page of a film, series or episode sends a link. Zephyr TV opens ztv:// links, stremio:// links and the addresses of Stremio add-ons, also when they are shared to it. It adds an add-on only after you confirm it.
- The TV inputs button does not show on a device without inputs.
- When the home screen starts, the focus is on the Play queue.
- The texts say "device" where they said "TV" for the device that Zephyr TV runs on.

## 3.4.0-beta.13

- The texts of Zephyr TV say "device" where they said "TV" for the device it runs on, as it runs on phones and tablets too. For example: "Streams in the device's language first", "This device has no voice search".
- "TV" stays where it means TV: TV channels, TV guide, TV inputs, Watch on TV.

## 3.4.0-beta.12

- On a phone or tablet, in the player, swipe up or down on the left for the brightness and on the right for the volume. In the middle, on a TV channel, a swipe changes the channel.
- On a phone or tablet, pinch the picture to fill the screen, or to fit it again.
- On a phone or tablet, the player has a 🔒 button that locks the controls. Tap the picture, then 🔓, to unlock them.
- On a phone or tablet, when you leave the player while a video plays, it goes on in a small window (picture-in-picture).
- At the end of an episode, the next one starts after 10 seconds. You can start it at once, or stay.
- On a phone or tablet, an app that has no rows opens with one tap.
- On a phone or tablet, pull the home screen down from the top to read the rows of the app again.
- On a phone or tablet, Spotlight shows dots, or a count, for its titles. Taps and long presses vibrate a little.
- On a tablet, a row shows more cards.
- On a phone or tablet, the side panels have ← at the top left, to go to the page before, and ✕ at the top right.
- New: links. **Share** on the page of a film, series or episode sends a link: Zephyr TV opens it on another phone or tablet.
- Zephyr TV opens ztv:// links, stremio:// links and the addresses of Stremio add-ons, also when they are shared to it from another app. It adds an add-on or a repository only after you confirm it. An extension shows what it is before it installs.
- On a phone or tablet, hold the Zephyr TV icon for **Search** and **Play queue**.

## 3.4.0-beta.11

- On a phone or tablet, when you come back from the player, the home screen stays as you left it: the page that was open (for example the page of a film) and the app or virtual app you selected. Before, the home screen could start again from the beginning.

## 3.4.0-beta.10

- The page of an episode shows what that episode is about. Before, it could show the description of the series.
- When TMDB has no description of an episode in the language of the TV, and the catalog has none, Zephyr TV shows the English one of TMDB.
- The pages of a season and of an episode show again when the names and descriptions in your language arrive.
- When there is no description of an episode, the page says so.

## 3.4.0-beta.9

- New: **WARP for Zephyr TV**, in **Hide your IP (Cloudflare WARP)**. Zephyr TV, and only Zephyr TV, goes through the free WARP network of Cloudflare: the sites and the servers of the videos see an address of Cloudflare and not yours. The 1.1.1.1 app is not necessary.
- Android asks one time to allow the VPN. When you start Zephyr TV again, WARP starts again.
- In the lists of streams, the source of each stream is in italics, not in violet.
- On a phone or tablet, Dolby and DTS sound plays in the versions downloaded from the releases too. Before, the decoder could be left out of them.

## 3.4.0-beta.8

- In the list of streams (with **Stream choice** set to **Manual**, and in the player), each stream has two lines. The top line tells what the stream is, and it scrolls when it is too long. The bottom line tells its source, in italics.

## 3.4.0-beta.7

- New: **Hide your IP (Cloudflare WARP)**, in **Extra features**. It says whether a VPN is on, and opens Cloudflare WARP or its Play Store page.
- With WARP on, the sites that add-ons, plugins and extensions read, and the servers of the videos, see an address of Cloudflare and not yours.

## 3.4.0-beta.6

- On a phone or tablet, the status bar of the device (time, network) does not show over the home screen. Swipe down from the top to see it for a moment.
- To show it always, turn on **Phone status bar** in **Appearance & wallpapers**.

## 3.4.0-beta.5

- When you come back from the player to the page of a film, the focus is on the row you selected: **Watch** or **Watch on**. Before, it was on the description.
- The page of a TV channel stays open while the channel plays. When you come back, it shows again with the focus on **Watch**, also from the search results.

## 3.4.0-beta.4

- On a phone or tablet, a tap on the progress bar of the player goes to that point. Before, it went to the middle.
- When the home screen starts, the focus is on the Play queue, not on Spotlight.
- On a phone or tablet, a swipe on the Favourites row only scrolls it. Before, it selected an app by itself, and its rows loaded under it.

## 3.4.0-beta.3

- On a phone or tablet, the player plays Dolby (AC3, E-AC3) and DTS sound. Before, these films and channels had no sound there.
- On a phone or tablet, a PIN page (layout lock, 18+ lock) opens the number keyboard of the device. Tap the boxes to show it again.
- On a phone or tablet, each side panel has an X at its top left to close it. A tap beside the panel closes it too. The audio and subtitles panel of the player has an X too.
- On a phone or tablet, the home screen goes back up when the rows under the apps get fewer. Before, after you scrolled down the rows of one app and tapped an app with fewer rows, the top of the screen stayed out of view.
- On a phone or tablet, Spotlight follows your finger when you swipe it to the side. Tap its title to show its buttons. Tap it again to show all of the description.

## 3.4.0-beta.2

- On a phone or tablet, the rows lower on the home screen react to a tap and scroll to the side. Before, only the first rows did.
- On a phone or tablet, what a TV does with a QR code and a phone is done on the device itself:
  - To type an address, a key or a name, use the keyboard of the device.
  - To add a photo, a backup or an extension file, select **Choose a file**.
  - To save a backup, select **Save the file**.
- On a phone or tablet, the rows that offer to type something on a phone do not show, and the search has no QR code.

## 3.4.0-beta.1

- Zephyr TV works on Android phones and tablets too. It has an icon among their apps.
- With a finger, swipe up and down to scroll the home screen. Swipe the rows to the side.
- Tap an app once to show its rows under it. Tap it again to open it.
- Swipe Spotlight to the side to see the title before or after. Tap the title to show its buttons.
- In the player, tap the picture to show or hide the information. Tap the buttons to use them.
- On a film or an episode, double-tap the left or right side of the picture to go back or on 10 seconds. Drag the progress bar to go to another point.
- On a TV channel, swipe up or down to go to the next or the previous channel.
- Zephyr TV turns with the device, in both landscape positions.
- The TV inputs button in the top bar does not show on a device without inputs, for example a stick, a phone or a tablet.

## 3.3.4

- A YouTube video or live of an extension (for example a webcam) opens on its page in the YouTube app. Before, the YouTube app opened on its home screen.

## 3.3.3

- The standard documents the extension repositories (`repository-zephyrtv.json`). Zephyr TV's own repository is now online: OMG Premium TV and Live Webcams are suggested again in **Zephyr Extensions**.
- A TV channel or webcam that plays in the YouTube app no longer closes the player. Before, the player closed and showed the home screen again.
- When the player can't look for the streams, it says so. It doesn't close.

## 3.3.2

- While a search is open, selecting search opens the panel with its words and filters kept.

## 3.3.1

- In search filters, **Type of content** offers every available type: TV channels, Radio, Videos, Podcasts, and more.
- When 18+ content shows, its titles and channels appear in search results under their own **Adult content** row.
- In search filters, **Adult content → Only adult content** shows all adult titles found.

## 3.3.0

- In **Extra features**, the **Extensions** entry is now **Zephyr Extensions**.
- A film that is still only in cinemas in your country has a small **In cinemas** tag in the bottom-right corner of its card. The information comes from TMDB (the key is necessary).
- New setting: **Content → Hide films not yet released** (off by default). It hides from Spotlight and the apps' rows the films that are not out at home yet: still only in cinemas, or still to come. A film is hidden only when TMDB says so for sure.
- A film or episode with Dolby or DTS sound no longer stops after a skip forward or back. On some TVs, such sound didn't start again after a skip, so the picture stayed still. Now the player starts the stream again at the new position.

## 3.2.0

- The page of a film or an episode looks for the streams when it opens. **Watch** shows how many streams there are, and the player starts with them. When no source has streams, the page says so before the player opens.
- A TV channel's streams are found when its card stays selected for a moment. A channel made of several (for example HD and SD) has all its streams ready when it starts.
- The streams found stay ready for 90 seconds, for the launcher and the player. A search that is still going on is not done again.
- Subtitles are off by default. The player shows only the subtitles that a stream forces.
- New setting: **Content → Subtitles always on**. A subtitle choice made in the player stays until the player closes.

## 3.1.1

- When a channel, film or episode starts to play, the player shows its information banner for 5 seconds, as **OK** does.
- The player plays HLS streams with WebVTT subtitles again. Since 3.0.0, these streams stopped with "No streams available".
- In Spotlight, the play mark of **Watch** shows when the button has the focus. Before, it was white on the white button.

## 3.1.0

- The backup keeps more settings: the TV guide address, the channel logos from iptv-org, and how the HDMI inputs show.
- The backup keeps the data of each user: the titles watched and **Continue Playing**. Restore puts them back. The Trakt account is not in the backup: sign in again from your phone after a restore.

## 3.0.0

- New: **Extensions**, in **Settings → Extra features → Extensions**. Extensions add films, series, TV channels, radio stations and videos. They run on the TV, apart from everything else.
- Add an extension from the address of its manifest-zephyrtv.json, or send its .zip file from your phone. **OMG Premium TV** is suggested in the list: select it to install it.
- An extension with content of its own has its own app on the apps row. **Where it shows** can put its content in the collectors instead: Films, TV Series, TV Channels, Radio, Videos, Courses, Podcasts, Audiobooks and Events.
- Each extension has **Options**, with lists of items such as playlists and accounts. Type the fields of an item on your phone in one step.
- **Add-ons and Plugins** is now **Extra features**. **Virtual apps and integrations** holds where TV channels, films, TV series, radio stations and adult content show. Films and TV Series are two settings.
- Radio stations show apart from TV channels and play at once. While one plays, its logo, its name and the song on air show on the screen.
- The player plays more channels: channels with their sound out of step with their picture, channels with their sound in a stream of its own, and rtsp://, rtmp:// and udp:// streams. A stream that stops loading starts again by itself. When the TV cannot play the sound, the picture plays alone.
- When no stream works, the player tells why.
- Extensions and Nuvio plugins run in separate processes. When one stops responding, Zephyr TV stops it and starts it again.
- The posters, backdrops and logos of films and series are kept on the TV after the first download. Rows, search results and title pages show them at once, also after Zephyr TV restarts, and Zephyr TV does not download them again.
- The player uses the channel logos that the home screen already keeps, so the logo shows at once while a channel loads.

## 3.0.0-beta.8

- A stream that played and then stops loading, for example after a network drop, starts again by itself, up to two times. Before, the player went to the next stream or said that no stream works.
- Streams at rtsp://, rtmp:// and udp:// addresses play. Before, they were left out of the list.
- When the TV cannot play a channel's sound, the channel plays with the picture only, and a message tells it.
- A server that refuses the player now gets a second try as VLC, when the playlist gives no User-Agent of its own.
- When no stream works, the player tells why: the server's certificate is not valid, the server refuses access, the stream no longer exists, the server does not answer, the format is not supported, or the stream does not start.

## 3.0.0-beta.7

- Channels with their sound in a stream of its own, such as Radio 105 TV and Virgin Radio TV, stopped after a few seconds since 3.0.0-beta.4. Now they play.
- **Virtual apps and integrations** has **Films** and **TV Series** as two settings: each can show in its own virtual app, in an app for each add-on, or nowhere. A setting made before applies to both.
- New: **Radio**, in **Virtual apps and integrations**. By default the radio stations of every extension show in the **Radio** virtual app. You can keep them in the app of each extension, or switch them off.
- **Check for updates** in **Extensions** tells which extensions it could not check or update, instead of saying that there are no updates.

## 3.0.0-beta.6

- While a radio station plays, the song on air shows under its name, when the station sends it. The song changes when the station sends a new one.

## 3.0.0-beta.5

- Radio stations in M3U playlists (radio="true") show apart from the TV channels, in rows of their own. Select one to play it at once. Its logo and name stay on the screen while it plays.
- With **Where it shows** set to the collectors, an extension's radio stations go to **Radio**.

## 3.0.0-beta.4

- Some live channels have their sound hours away from their picture, for example RTL 102.5 TV in some playlists. The player stayed on loading and then showed that no stream works. Now the player moves the sound onto the picture, and the channel plays.
- While a channel loads, its logo shows in a wide box, as on the channel cards.

## 3.0.0-beta.3

- OMG Premium TV no longer comes inside Zephyr TV. **Extensions** suggests it: select it to install it from its address. Zephyr TV installs the latest version.
- You can remove every extension. A suggested extension that you remove shows as suggested again.

## 3.0.0-beta.2

- New: **Extensions**, in **Settings → Extra features → Extensions**. Add an extension from the address of its manifest-zephyrtv.json, or send its .zip file from your phone. Zephyr TV shows what the extension is before it installs it.
- An extension with content of its own has its own app on the apps row, with its logo. Its channels, films and series are in that app.
- **Where it shows** puts the content of an extension in the collectors instead: Films, TV Series, TV Channels, Radio, Videos, Courses, Podcasts, Audiobooks and Events.
- Each extension has **Options**. Lists, such as playlists or accounts, have items that you can add, change, move and remove. Type the fields of an item on your phone in one step.
- New: **OMG Premium TV** comes with Zephyr TV. Add your M3U playlists or Xtream accounts in its **Options**. Its channels show with their groups, logos and TV guide.
- The section **Add-ons and Plugins** is now **Extra features**. **Virtual apps and integrations** holds the settings for where channels, films and adult content show.
- Extensions and Nuvio plugins run in separate processes. When one stops responding, Zephyr TV stops it and starts it again.

## 3.0.0-beta.1

- First beta of Zephyr TV 3. Version 3 adds **Extensions**, a new kind of add-on made for Zephyr TV. This beta prepares them. You cannot install extensions yet.
- Nuvio plugins run in a separate process. A plugin that stops responding or crashes no longer affects the home screen or the player. Zephyr TV stops it and starts it again.
- The documentation for extension developers is in the Zephyr TV repository, in docs/extensions.md.

## 2.2.2

- The cards of the add-ons and the search results show the pictures of the main catalog, as the other catalogs do. A title looks the same everywhere.
- When the main catalog has no picture for a title, the card and the title page show the picture of its add-on or plugin.

## 2.2.1

- Nuvio plugins can keep data from one run to the next, for example a token that expires. Zephyr TV removes this data when you remove the repository.
- **Options available** shows the notes of the plugin at the top of the page.

## 2.2.0

- New: **Options available**, under each Nuvio plugin that has options of its own. Set its switches, choices and texts there. Type a text with the remote, or paste it from your phone.
- New: **Order of the plugins**, on the page of a Nuvio repository. Select a plugin with OK, then select the place for it with OK. Zephyr TV asks the plugins for streams in this order.
- In the rows of the other catalogs in **Content catalog**, the cards show the pictures of the main catalog. A title looks the same in every row.
- The page of Nuvio plugins tells that sources that need WebSocket do not work.

## 2.1.3

- In the player, **Stream** groups the streams by quality, the highest first.
- **Continue Playing** starts a film or episode with the stream it played before, without looking for others. When that stream no longer plays, the player looks for a new one.
- With **Quick start**, when no source has a stream in the preferred quality, the player waits for all the sources, up to 30 seconds, and starts the best one a step below.
- Each stream starts with the default audio: in the language of the TV, when the stream has it. The audio you choose is for that stream only, and does not carry over to the next stream.

## 2.1.2

- New: **Guide**, in **Settings → System**. The user guide, chapter by chapter, in Italian on a TV in Italian and in English in every other language.
- The cards in **Continue Playing** show the wide picture of the film or series with its logo, as the Films and TV Series rows do, instead of its poster.
- When you lock 18+ content, Zephyr TV goes back to the home screen with focus on the first app, Continue Playing. The same happens when 18+ locks again by itself, for example after standby.

## 2.1.1

- Before you choose an audio language in the player, it plays the audio in the language of the TV, when the stream has it. Before, it played the stream's default audio, often English.

## 2.1.0

- The Settings section is now **Add-ons and Plugins**. Its **TV Channels**, **Films and TV Series** and **Adult Content** have the same choices: **System TV app** (TV channels only), **Virtual app**, **One app per add-on**, and **With the others** or off.
- **Adult Content** can now give each adult add-on an app of its own.
- When you choose **Virtual app**, the app goes into your favourites. You can take it out again.
- New: **Quick start**, in **Content**, on by default. A film or episode starts with the first stream in the preferred quality that works, without waiting for all the add-ons and plugins. The others keep looking, and their streams join the list in the player.
- **Streams in the TV's language only** is now **Streams in the TV's language first**. The streams in the language of the TV come first, then those that say no language, then those in other languages, as a last choice. They are no longer hidden.
- **Hide streams without a language** is now off by default.
- When no stream in the language of the TV has come yet, the player waits for all the add-ons and plugins before it plays a stream in another language, or one that says no language. Quick start plays only a stream in the language of the TV.
- Quick start needs a preferred quality. With **Highest**, the player waits for all the add-ons and plugins, up to 30 seconds, and then starts the best stream. The same happens when quick start is off.

## 2.0.1

- A title page no longer asks the add-ons and plugins for streams when it opens. The player asks them when you select **Watch**, or the streams page does when **Stream choice** is **Manual**.
- The player says what it does: **Loading the available streams…**, then **Checking which sources work…**, then **Loading stream 1 of 5…**.
- The **Watch on** rows with the number of streams are gone. Set **Stream choice** to **Manual** to pick the source.
- New: **Streams in the TV's language only**, in **Content**, on by default. Films and series show and play only the streams in the language of the TV. Plugins for other languages are not asked.
- New: **Hide streams without a language**, in **Content**, under **Streams in the TV's language only**, on by default. A stream from a plugin that says no language counts in the plugin's languages.
- The player tries the streams with the highest quality first, among those that work. In the manual list, each source's streams come with the highest quality first.
- In Settings, Back goes to the row you left the page from. Before, focus could land on another row.
- New: **Preferred quality**, in **Content**, under **Stream choice**: **Highest** by default, or 2160p, 1440p, 1080p, 720p, 480p. With 1080p, for example, the player tries 1080p and lower first, then the higher ones. The 4K streams stay in the list.
- **TV channels**, **Films and series** and **Adult add-ons** are now on the **Add-ons and plugins** page, for add-ons and plugins alike. **Stremio add-ons** has the list of add-ons and **Add an add-on**.

## 2.0.0

- New: **Nuvio plugins**, in **Add-ons and plugins**. Add a plugin repository from your phone or with the remote. Each plugin has its own switch.
- The plugins find streams for films, series and TV channels. Their streams show as **Watch on** rows on the title page, and the player uses them too.
- You can switch off an add-on or a plugin repository, and move a repository up or down.
- The player checks all the streams of a title at the same time, and starts with those that answer with a video. It waits for slow plugins, and skips dead links and web pages.
- New: **Stream choice**, in **Content**. Set it to **Manual** to pick the stream yourself from one list of all the add-ons and plugins.
- For series, the player has **Previous episode** and **Next episode**. At the end of a season, it asks if you want to start the next season.
- A title page shows what the title is about at once, before its other details load.
- A search with filters and no words looks in all the catalogs of **Content catalog**, the main catalog first.
- When a stream fails, **Settings → System → Problems** shows its source, its server and what the server sent.

## 2.0.0-beta.5

- The player checks all the streams of a film or episode at the same time, and tries first those that answer with a video. Dead links and web pages no longer make you wait.
- The player no longer misses the streams of slow plugins. It starts with the first streams, and adds the others when they come. If all the streams so far fail, it waits for the others and shows "Looking for more streams…".
- Web pages that some plugins give as streams are skipped.
- More Nuvio plugins work, for example DVDPlay and MalluMV.
- When a stream fails, Settings → System → Problems shows its source, its server and what the server sent.

## 2.0.0-beta.4

- In the player, the lines of the stream, the audio and the subtitles under the progress bar scroll when they are too long.
- A title page shows what the title is about at once, before its other details load. Its episodes in your language come after, and focus stays where it is.
- Plugin streams written into their address (MovyITA, VixSrc) now play: Zephyr TV reads what they are from their first lines.
- A stream you pick by hand plays even if the check before it fails. Some servers refuse only the check.
- Zephyr TV no longer passes to the player the headers it sets itself, such as Accept-Encoding. With some plugins they stopped the stream.

## 2.0.0-beta.3

- In the player, a series can go back to the episodes before the one you started, not only on to the next ones.
- The player has **Previous episode** and **Next episode** buttons for series. The remote's previous and next keys do the same.
- A series stops at its first and last episode. It does not go round.
- At the end of the last episode of a season, the player asks if you want to watch the first episode of the next season.
- New: **Stream choice**, in **Content**. Set it to **Manual** to pick the stream yourself: **Watch** shows the streams of all the add-ons and plugins in one list, with the source of each.
- A name that is too long for its row scrolls when the row has focus, for example the name of a stream.

## 2.0.0-beta.2

- A search with filters and no words finds titles again with every catalog. Before, with Nuvio Catalog as the main catalog, it found nothing.
- A search with filters and no words looks in all the catalogs of **Content catalog**, the main catalog first.
- A search for a year and a genre together finds more titles.
- The genres in the search filter are those of the main catalog.

## 2.0.0-beta.1

- New: **Nuvio plugins**. Settings has **Add-ons and plugins**, with **Stremio add-ons** and **Nuvio plugins**.
- Select **Add a repository** to add a Nuvio plugin repository, from your phone or with the remote. Each plugin has its own switch.
- The plugins find streams for films, series and TV channels. Their streams show as **Watch on** rows on the title page, after the add-ons, and the player uses them too.
- Mark a repository 18+ to show its plugins only when 18+ content is unlocked.
- Zephyr TV reads each repository again once a day, for new plugins and new versions.
- Plugins that use cheerio or crypto-js work too: Zephyr TV has them built in, as Nuvio does.
- You can switch off an add-on or a plugin repository and switch it on again. When it is off, it keeps its settings, but its content does not show.
- Select a plugin repository to move it up or down. Its **Watch on** rows come in this order, as the add-ons' do.

## 1.5.2

- In **Search**, **Say it** comes before **Filters**.
- The search filter **Films or series** is now **Type of content**: **All**, **Films**, **Series** or **TV channels**.
- The search filters have **Adult Content**: **Show**, **Do not show** or **Only adult content**. It shows only when 18+ content is unlocked. When 18+ is locked, adult content never shows in the search.

## 1.5.1

- When you dictate a search, the words show in the search box before the search starts.
- The search results tile shows at once, with the words you search for, while the results load.
- When the TV goes to standby or turns off, 18+ content locks again.

## 1.5.0

- **Content catalog** can have more than one catalog. Select **Add a catalog** to add Cinemeta, Nuvio Catalog, a catalog added before, or a new address.
- The first catalog is the main catalog. It gives the details, the search and the pictures of the titles. When it does not have a title, Zephyr TV asks the other catalogs in their order.
- The other catalogs add their rows to **Films** and **Series**, in their order. Select a catalog to move it up or down, or to remove it.

## 1.4.0

- A film page shows **Watch on** for each add-on that has the film, with its icon and the number of streams. Before, only episodes had this.
- When you add an add-on with channels and with films or series, the message tells all of them.
- **Catalog source** is now **Content catalog**, in **Content**. Select the catalog there.
- **Complete with TMDB** on the **Content catalog** page shows titles of the catalog in the language of the TV. It is off with Nuvio Catalog, because Nuvio is in that language already.
- The TMDB key, the TMDB language, the services and the suggested apps are on the **Content catalog** page.
- **TMDB Spotlight** is now **Spotlight**. It has only the settings of the Spotlight banner.
- In the Glass theme, the text on title and channel pages shows without a pane around it, as the title does.
- New: **18+ lock**, in the users menu, in **Settings**. When it is on, adult add-ons do not show in the apps row, the search or the rows.
- Select **Unlock 18+** in the users menu and type the PIN to show adult add-ons for 2 hours. You can set it to stay unlocked until you select **Lock 18+**.
- An add-on that says it has adult content in its manifest always counts as 18+.
- New: **Adult add-ons**, in **Add-ons**. Set it to **In Adult Content** to show the channels, films and series of adult add-ons in an app of their own, **Adult Content**. They do not show in the other apps. With the 18+ lock, the app shows only when 18+ is unlocked.
- In **Add-ons**, each add-on shows its icon before its name. **Watch on** rows show the icon of the add-on too.

## 1.3.0

- Zephyr TV shows the catalogs of add-ons with types of their own, for example adult add-ons. It plays their titles as films.
- Zephyr TV waits longer for streams from slow add-ons, for example AIOStreams. It waits less when one add-on already has streams.
- When one catalog of an add-on fails, Zephyr TV keeps the other catalogs.
- **Catalog source** has **Nuvio Catalog (TMDB)**. It shows films and series in the language of the TV.
- On the first start, Zephyr TV asks you to choose Nuvio Catalog or Cinemeta.

## 1.2.10

- The text about a film or series on its page shows without a box around it.
- The app buttons on a title page show a ring when they have focus. They do not grow and get cut off.
- When a film or episode starts, the player shows the wide picture of the title with its logo, without a box.
- The player rounds the corners of the picture when it has no transparent parts.
- Zephyr TV does not open App info or the Zephyr TV switch in notification access directly. Some TVs showed that the app is not safe.

## 1.2.9

- **Show what's playing** opens the Zephyr TV switch in notification access, where the TV has it (Android 11 and newer).
- Zephyr TV skips the empty settings screens of some TVs and shows the ADB command at once.
- On a TV with little memory, **Show what's playing** says that it may not work there.
- On Android 13 and newer, the Home button setup has **Open App info**. Use it to allow restricted settings.
- **Default launcher** tries the TV's home app settings, then the Android home app chooser, then shows the ADB commands.
- The ADB commands include one that makes Zephyr TV the home app.
- **Cinemeta library** is now **Catalog source**. Cinemeta stays the default.
- Select **Add a catalog** to add another catalog add-on. Select it in the list and select **Use this catalog** to use it in place of Cinemeta.

## 1.2.8

- Focus stays on its card when a row under an app changes, for example when names in your language arrive. Before, focus on a lower row went back up to the apps.

## 1.2.7

- In the Glass theme, the title and channel pages show the glass pane behind their picture, as the settings pages do.
- In the Glass theme, the title and channel pages use glass panes under the picture, like the cards on the home screen. This includes the description and the buttons.
- Focus makes a glass button lighter. Its text stays white.

## 1.2.6

- You can navigate left and right between streaming apps in title details.
- Pressing down from the description moves focus to the first app.
- The player receives the exact cover poster shown in the details panel.
- The player displays a full-screen blurred background of the title artwork while loading.

## 1.2.5

- Trakt synchronization now requests full episode progress to correctly mark all watched episodes in series details.
- In the player, the channel and title logo now has rounded corners.
- A soft blurred version of the logo shows behind it as a background.

## 1.2.4

- The play icon changes color when a watch button is in focus.
- The title detail page starts with focus on the description.
- Series detail pages list seasons first.
- In season detail pages, press left or right to switch between seasons.
- Available streaming apps show as a horizontal row of icons in title details.

## 1.2.3

- Trakt synchronization now imports watched series even when individual episode details are not returned by Trakt.

## 1.2.2

- The **Films**, **Series** and **TV channels** icons are larger on their home screen tiles.

## 1.2.0

- Stremio add-ons have an **Adult content (18+)** setting. Content from these add-ons does not save viewing history or progress, and does not show in Continue Playing.
- Search filter options are collapsed by default under a **Filters** row.
- In the search panel, you can navigate down to focus the QR code.
- In the Series TV virtual app, the **Series watched** row now correctly lists your series watched from Trakt.
- The **Films**, **Series** and **TV channels** tiles use updated icons with transparency and support greyscale in monochrome mode.

## 1.1.0

- In **Updates**, Down now goes from **Receive betas** to the notes of the version.
- The users icon shows the first character of the name: a letter, or an emoji. To type a name with an emoji, select **Type it on your phone**.
- **Rename sections** is only for the Films, Series and TV channels tiles, and for the tiles of the add-ons.

## 1.0.0

- Piume is now **Zephyr TV**: a new name and a new home, github.com/mccoy88f/Zephyr_TV. Zephyr TV is an app of its own, so it installs next to Piume.
- When Zephyr TV starts for the first time, it takes from Piume your settings, your users, what you watched, your progress and your Trakt accounts.
- When Zephyr TV is your Home, it asks if you want to uninstall Piume.
- Zephyr TV can restore the backups of Piume.
- Zephyr TV has a new logo and a new banner on the home screen of the TV.
- The **Films**, **Series** and **TV channels** tiles have their own pictures.
- **Zephyr TV settings → System → About** shows the version, the credits and the license, with QR codes to the GitHub pages of mccoy88f, of the source code and of Plume Launcher.
- When you select a film or series, its page opens at once and shows **Loading** until the information is there.
- The page of a series tells you that you can hold OK on an episode to mark it.
- Search has **Clear the filters**. The results of a search with words also show the filters.
- In the list of years, Left and Right go back and forward 10 years.
- With Trakt, the first sync sends to Trakt what you watched before. After that, what you remove on Trakt is removed in Zephyr TV too. A title that you finish elsewhere leaves Continue Playing.
- An episode that you watch to the end in Zephyr TV counts as watched on Trakt too, also when it is short.
- Long downloads (TV guide, channel logos, updates, Trakt) do not slow down the pages and the search any more.
- To open **Settings** in the users panel, you must type the PIN when the layout lock is on. Changing the user in use does not need it.
- Zephyr TV does not disconnect Trakt by itself any more when the home screen and the player renew the access at the same time.
- When Trakt refuses the account, Zephyr TV tells you to connect it again. When Trakt refuses a sign-in, the TV tells you at once.
- On the page of a film, series or episode, the focus stays on its row when the page gets new information.
- What you watch is not lost any more when the player and the home screen save it at the same time.
- A series gets ✓ when you watched all its episodes. Specials do not count.

Before Zephyr TV, this app was called Piume. The versions of Piume follow.

## 4.2.0

- Films and series from Stremio add-ons. **Cinemeta**, the free library of Stremio, fills the new **Films** and **Series** tiles with rows. To give each add-on its own tile, select **Piume settings → Stremio add-ons → Films and series**.
- Cinemeta is always on. To use another Cinemeta address, select **Piume settings → Stremio add-ons → Cinemeta library**.
- With a TMDB key, the names, posters, genres and descriptions of films and series, and the names of episodes, are in your language.
- The cards show the year, the genre and the rating, with the icon of their tile. A ✓ shows the titles that you watched.
- Select a film to see its page, with **Watch**, the rating, the trailer and the services that have it. When one add-on alone has the streams, the page says **Watch on** and its name.
- On the page of a series, Left and Right change the season. Select an episode to see its page and its streams. When more than one add-on has streams, the page has **Watch on** for each add-on.
- Piume plays films and episodes in its own player. It tries the streams of all the add-ons, and the next one if a stream does not work. Only direct links play, not torrents.
- In the player, Left and Right go back and forward 10 seconds. CH+ and CH- go to the previous and next episode. When an episode ends, the next one starts.
- The player shows the season, the number and the name of the episode. The names of streams show on two lines. The sound goes to the audio output of the TV, also to external speakers.
- When you go back from the player, the page that you came from shows again.
- Films and episodes that you begin show in **Continue Playing**. When an episode ends, the next episode shows there with **Up next**.
- Piume remembers the films and episodes that you watch to the end. A watched film has **Watch again**. To change a mark, select **Mark as watched** or **Mark as not watched**. On a series, hold OK on an episode, or select **Mark season as watched**.
- The **Films** tile has a **Films watched** row at the bottom, and the **Series** tile has a **Series watched** row. The most recent is first.
- The page of a film or episode shows when you watched it. The page of a series shows the last episode that you watched.
- Piume has users. Select the users icon, left of search, and select a name to use that user. The icon shows the first two letters of the name. Each user has their own Continue Playing and ✓ marks.
- To add, rename or remove a user, or to connect Trakt, select **Settings** under the names.
- Each user can connect a Trakt account. Select **Connect Trakt** and scan the code with your phone. What you watch in Piume goes to Trakt. What you watched elsewhere gets ✓, and where you paused shows in Continue Playing.
- Search finds films and series in Cinemeta and in the add-ons. With a TMDB key, it also finds them by their names in your language. A result opens the same page as in the Films and Series tiles.
- Search has filters: **Films or series**, **Year** and **Genre**. Select **Search** with no words to find the titles for the filters.
- Spotlight works without a TMDB key: it shows the popular films and series of Cinemeta. With a TMDB key, you can still select a TMDB list in **Piume settings → Spotlight → Source**. Spotlight has a **Watch** button.
- To give a section your own name, hold OK on an app and select **Rename sections**.

## 4.1.0-beta.6

- This version is a beta. To get betas as updates, turn on **Piume settings → Updates → Receive betas**.
- Piume has users. Select the users icon, left of search, to add a user or to change the user in use. Each user has their own Continue Playing and ✓ marks.
- Each user can connect their Trakt account. Select the user, then **Connect Trakt**, and scan the code with your phone.
- With Trakt, what you watch in Piume goes to your Trakt history. What you watched elsewhere gets ✓, and where you paused shows in Continue Playing.

## 4.1.0-beta.5

- This version is a beta. To get betas as updates, turn on **Piume settings → Updates → Receive betas**.
- Piume remembers the films and episodes that you watch to the end. Their cards and pages show ✓.
- The page of a film that you watched has **Watch again**. To change the mark, select **Mark as watched** or **Mark as not watched**.
- On the page of a series, hold OK on an episode to mark it as watched or not watched. To mark all the episodes of the season, select **Mark season as watched**.
- When an episode ends, the next episode stays in **Continue Playing** with **Up next**. Continue Playing shows one card for each series.
- The page of a series opens on the season and the episode to watch next.
- Cinemeta is the source of all films and series: the Films and Series tiles, the search and Spotlight. TMDB only translates them and adds the trailer and the services.
- Search finds films and series in Cinemeta and in the add-ons. With a TMDB key, it also finds them by their names in your language.
- Select a search result to see the same page as in the Films and Series tiles, with its seasons, episodes and streams.
- Spotlight has a **Watch** button when an add-on has streams for films or series. It opens the page of the title.

## 4.1.0-beta.4

- This version is a beta. To get betas as updates, turn on **Piume settings → Updates → Receive betas**.
- On the page of a series, Left and Right go to the previous and next season.
- Select an episode to see its page: its picture, season, number, name, date and description. Piume then asks the add-ons for its streams.
- When more than one add-on has streams for the episode, the page has **Watch on** for each add-on, with the number of streams.
- The player shows the season, the number and the name of the episode.
- When you go back from the player, the page of the film, series or episode shows again, with its progress.
- Spotlight works without a TMDB key. It shows the popular films and series of Cinemeta. With a TMDB key, their names, descriptions and genres are in your language.
- With a TMDB key, you can still select one of the TMDB lists in **Piume settings → Spotlight → Source**.

## 4.1.0-beta.3

- This version is a beta. To get betas as updates, turn on **Piume settings → Updates → Receive betas**.
- The cards of films and series show the year, the genre and the rating, with the icon of their tile.
- The page of a film or series shows the rating. With a TMDB key, it also has the trailer and the services that have the title.
- The page of a film or series and the player show the same picture as the card.
- To give a section your own name, hold OK on an app and select **Rename sections**. To get the name back, select **Original name**.
- Cinemeta is always on. To use another Cinemeta address, select **Piume settings → Stremio add-ons → Cinemeta library**.
- On the page of a search result, **Watch on** plays a film immediately. For a series, it shows the episodes.
- In the player, the names of streams show on two lines.
- The player sends the sound to the audio output of the TV, also to external speakers. It pauses when headphones or a Bluetooth speaker disconnect.

## 4.1.0-beta.2

- This version is a beta. To get betas as updates, turn on **Piume settings → Updates → Receive betas**.
- When only one add-on has streams for a film or series, its page says **Watch on** and the add-on's name (or **Resume from 12:34 on** the add-on), with the add-on's icon. The same is true on the page of a TMDB result.
- Films and series from Stremio add-ons. **Cinemeta**, the catalog of Stremio, fills the new **Films** and **Series** tiles with rows. To give each add-on its own tile, select **Piume settings → Stremio add-ons → Films and series**. You can turn Cinemeta off in the same section.
- Select a film or a series to see its page. A film has **Watch**. A series has its seasons and episodes.
- Piume asks all the add-ons that have streams for the title. It plays the first stream that works, and tries the next one if it does not work. To choose another stream, use the **Stream** button in the player.
- Only direct links play (http addresses, also .php addresses). Torrents do not play.
- In the player, Left and Right go back and forward 10 seconds (more if you hold them). CH+ and CH- go to the previous and next episode. When an episode ends, the next one starts.
- The films and episodes that you begin show in **Continue Playing** with their progress. They start again where you stopped.
- Without a TMDB key, search finds films and series in the add-ons' catalogs. With a TMDB key, the page of a film or series has **Watch with the add-ons**.
- You can add an add-on that has only films and series, with no TV channels.
- Cinemeta is in English only. With a TMDB key, the names, posters, genres and descriptions of films and series, and the names and descriptions of episodes, come from TMDB in the language of Piume. What TMDB does not have in your language stays in English.

## 4.1.0-beta.1

- This version is a beta. To get betas as updates, turn on **Piume settings → Updates → Receive betas**.
- Films and series from Stremio add-ons. **Cinemeta**, the catalog of Stremio, fills the new **Films** and **Series** tiles with rows. To give each add-on its own tile, select **Piume settings → Stremio add-ons → Films and series**. You can turn Cinemeta off in the same section.
- Select a film or a series to see its page. A film has **Watch**. A series has its seasons and episodes.
- Piume asks all the add-ons that have streams for the title. It plays the first stream that works, and tries the next one if it does not work. To choose another stream, use the **Stream** button in the player.
- Only direct links play (http addresses, also .php addresses). Torrents do not play.
- In the player, Left and Right go back and forward 10 seconds (more if you hold them). CH+ and CH- go to the previous and next episode. When an episode ends, the next one starts.
- The films and episodes that you begin show in **Continue Playing** with their progress. They start again where you stopped.
- Without a TMDB key, search finds films and series in the add-ons' catalogs. With a TMDB key, the page of a film or series has **Watch with the add-ons**.
- You can add an add-on that has only films and series, with no TV channels.
- Cinemeta is in English only. With a TMDB key, the names, posters, genres and descriptions of films and series, and the names and descriptions of episodes, come from TMDB in the language of Piume. What TMDB does not have in your language stays in English.

## 4.0.2

- In the player, OK puts a frame on the program on now. Press OK again to see the full description. Press Down to go to the buttons, and Up to go back to the program.
- The player buttons are now icons. They are on the right, next to the stream line and the audio line.
- In search, the page of an add-on channel shows the app it plays from, with its icon. For example, **Watch on OMG+ TV - DDT**.
- In **Continue Playing**, the card of the add-on channel you watched last has a small icon, as the other cards do. It is the icon of the app it plays from: the add-on's app, the IPTV app or the TV app.

## 4.0.1

- The settings section **TV & IPTV** is now called **TV & EPG**.

## 4.0.0

- Piume can show the TV channels of Stremio add-ons, for example OMG+ TV. Piume settings have a new section, **Stremio add-ons**.
- Select **Add an add-on** and scan the QR code. Paste the address of the add-on's manifest on your phone. To type it with the remote, select **Type the address with the remote**.
- The channels of an add-on show as rows. The first row has all the channels. Then each category has a row of its own.
- Select **TV channels** to choose where the rows show: **In the TV app**, **In an IPTV app** or **An app per add-on**. Without a TV app, they show in the IPTV app. An app per add-on has the add-on's name and logo.
- Select an add-on and then **Move up** or **Move down** to change the order of its rows.
- The cards show the program on now with a progress bar, as the add-on gives it. Logos come from the add-on first, then from iptv-org.
- Select a channel to play it in the new Piume player. CH+ and CH- change the channel. You can also type the channel number, or press the Last channel key.
- When a channel loads, the player shows its logo and name. If a stream does not work, the player tries the next stream automatically.
- Press OK to show the banner with the program on now, the stream and its resolution. Press OK again to see the full description and what is next.
- When the banner shows, press Down, Left or Right to go to its buttons: **Pause**, **Audio**, **Subtitles** and **Stream**.
- When the banner does not show, Left and Right change the stream. Hold OK (or press Menu) to see the audio tracks and the subtitles. Piume remembers the languages you choose.
- The channel you watched last shows in **Continue Playing**. Select the tile of an add-on (or the IPTV app) to watch it again.
- Search finds the channels of the add-ons too. Search works also without a TMDB key.
- Hold OK on a channel of an add-on and select **Details** to see what the add-on tells about it.
- The row **Continue Watching** is now called **Continue Playing**, because it also shows music and other things that play.
- On the home screen, press Back on a card in a lower section to go back to the first section of the app.
- The lists of rows and sections in Piume settings have **Select all** and **Deselect all**.
- The backup includes the add-ons.
- Piume is larger: about 1.2 MB. The player needs the extra space.

## 4.0.0-beta.9

- This version is a beta. To get betas as updates, turn on **Piume settings → Updates → Receive betas**.
- In the player, press OK to show the banner. Then Up and Down go to the buttons **Pause**, **Audio**, **Subtitles** and **Stream**. They do not change the channel. When the banner is not shown, Up and Down change the channel as before.
- The player banner shows the resolution of the stream next to its name, for example **1080p** or **4K**.
- The player banner has a **Pause** button, first before **Audio**. Press it to pause the channel, and again (**Play**) to play it. While the channel is paused, the banner stays and shows **Paused**. A live channel that is paused for a long time goes back to the live broadcast when it plays again.
- When a channel loads, the player shows its logo and name in the middle of the screen. Below them it shows **Loading stream 1 of 3**, when the channel has more than one stream. If a stream does not work, the player tries the next one automatically. If no stream works, it shows **No stream available**.
- The player banner has the buttons **Audio**, **Subtitles** and **Stream**. While the banner shows, press Left or Right to go to them, then OK to open the list and choose. When the banner is not shown, Left and Right change the stream as before.
- Hold OK (or press Menu) to see the audio tracks and the subtitles together. The banner shows which ones play. Piume remembers the languages you choose for the next channels. The audio and subtitles keys of the remote also work.
- The player shows subtitles, also the picture subtitles that many IPTV streams have.
- In the player, the banner shows only the program on now and the stream. Press OK again to see the full description and what is next.
- In the player, Right no longer closes the player when the other stream does not work. The player tries the next stream, also the ones before it.
- In **Stremio add-ons**, select an add-on and then **Move up** or **Move down** to change the order. In the TV app and the IPTV app, the rows of the first add-on show first.
- The rows of a large IPTV add-on no longer stop the other apps. Before, while Piume loaded them, no app showed its rows.
- Piume keeps the rows of an add-on. When you go back to its tile, they show at once. Before, Piume loaded them again each time.
- Rows far down get their cards when you come near them. With many categories, the home screen stays smooth.
- Piume reads each add-on with fewer requests and keeps less on the TV.
- Logos and what is on come from the add-on first. Piume uses the logos from iptv-org and your TV guide only when the add-on has none, or when its logo does not load.
- In the player, CH+ and CH- (or Up and Down) go to the next and previous channel of the row. You can also type the channel number, or press the Last channel key.
- In the player, Left and Right change to another stream of the same channel. A stream that stops or does not start goes to the next stream automatically.
- In the player, OK or Info shows the channel's logo, its number in the row, the time, the program on now with a progress bar, what is next and the stream.
- The channel you watched last shows in **Continue Playing**. Select the tile of an add-on (or the IPTV app) to watch it again.
- Search finds the channels of the add-ons too, in the same row as the TV channels. It works also without a TMDB key.
- Hold OK on a channel of an add-on and select **Details** to see what the add-on tells about it.
- The row **Continue Watching** is now called **Continue Playing**, because it also shows music and other things that play.
- Piume settings have a new section, **Stremio add-ons**. Select **Add an add-on** and type the address of the add-on's manifest. You can also paste it on your phone.
- The TV channels of an add-on show as rows. The first row has all the channels. Then each category has a row of its own.
- Select **TV channels** to choose where the rows show: **In the TV app**, **In an IPTV app** or **An app per add-on**. Without a TV app, they show in the IPTV app.
- An app per add-on has the add-on's name and logo, from its manifest.
- Select a channel to play it in the Piume player. If a stream does not play, the player tries the next stream.
- The cards show the program on now, if the add-on gives it.
- Piume reads the channels of each add-on again every 15 minutes.
- The backup includes the add-ons.
- Piume is larger: about 1.2 MB. The player needs the extra space.

## 4.0.0-beta.8

- This version is a beta. To get betas as updates, turn on **Piume settings → Updates → Receive betas**.
- The player banner has a **Pause** button, first before **Audio**. Press it to pause the channel, and again (**Play**) to play it. While the channel is paused, the banner stays and shows **Paused**. A live channel that is paused for a long time goes back to the live broadcast when it plays again.
- When a channel loads, the player shows its logo and name in the middle of the screen. Below them it shows **Loading stream 1 of 3**, when the channel has more than one stream. If a stream does not work, the player tries the next one automatically. If no stream works, it shows **No stream available**.
- The player banner has the buttons **Audio**, **Subtitles** and **Stream**. While the banner shows, press Left or Right to go to them, then OK to open the list and choose. When the banner is not shown, Left and Right change the stream as before.
- Hold OK (or press Menu) to see the audio tracks and the subtitles together. The banner shows which ones play. Piume remembers the languages you choose for the next channels. The audio and subtitles keys of the remote also work.
- The player shows subtitles, also the picture subtitles that many IPTV streams have.
- In the player, the banner shows only the program on now and the stream. Press OK again to see the full description and what is next.
- In the player, Right no longer closes the player when the other stream does not work. The player tries the next stream, also the ones before it.
- In **Stremio add-ons**, select an add-on and then **Move up** or **Move down** to change the order. In the TV app and the IPTV app, the rows of the first add-on show first.
- The rows of a large IPTV add-on no longer stop the other apps. Before, while Piume loaded them, no app showed its rows.
- Piume keeps the rows of an add-on. When you go back to its tile, they show at once. Before, Piume loaded them again each time.
- Rows far down get their cards when you come near them. With many categories, the home screen stays smooth.
- Piume reads each add-on with fewer requests and keeps less on the TV.
- Logos and what is on come from the add-on first. Piume uses the logos from iptv-org and your TV guide only when the add-on has none, or when its logo does not load.
- In the player, CH+ and CH- (or Up and Down) go to the next and previous channel of the row. You can also type the channel number, or press the Last channel key.
- In the player, Left and Right change to another stream of the same channel. A stream that stops or does not start goes to the next stream automatically.
- In the player, OK or Info shows the channel's logo, its number in the row, the time, the program on now with a progress bar, what is next and the stream.
- The channel you watched last shows in **Continue Playing**. Select the tile of an add-on (or the IPTV app) to watch it again.
- Search finds the channels of the add-ons too, in the same row as the TV channels. It works also without a TMDB key.
- Hold OK on a channel of an add-on and select **Details** to see what the add-on tells about it.
- The row **Continue Watching** is now called **Continue Playing**, because it also shows music and other things that play.
- Piume settings have a new section, **Stremio add-ons**. Select **Add an add-on** and type the address of the add-on's manifest. You can also paste it on your phone.
- The TV channels of an add-on show as rows. The first row has all the channels. Then each category has a row of its own.
- Select **TV channels** to choose where the rows show: **In the TV app**, **In an IPTV app** or **An app per add-on**. Without a TV app, they show in the IPTV app.
- An app per add-on has the add-on's name and logo, from its manifest.
- Select a channel to play it in the Piume player. If a stream does not play, the player tries the next stream.
- The cards show the program on now, if the add-on gives it.
- Piume reads the channels of each add-on again every 15 minutes.
- The backup includes the add-ons.
- Piume is larger: about 1.2 MB. The player needs the extra space.

## 4.0.0-beta.7

- This version is a beta. To get betas as updates, turn on **Piume settings → Updates → Receive betas**.
- When a channel loads, the player shows its logo and name in the middle of the screen. Below them it shows **Loading stream 1 of 3**, when the channel has more than one stream. If a stream does not work, the player tries the next one automatically. If no stream works, it shows **No stream available**.
- The player banner has the buttons **Audio**, **Subtitles** and **Stream**. While the banner shows, press Left or Right to go to them, then OK to open the list and choose. When the banner is not shown, Left and Right change the stream as before.
- Hold OK (or press Menu) to see the audio tracks and the subtitles together. The banner shows which ones play. Piume remembers the languages you choose for the next channels. The audio and subtitles keys of the remote also work.
- The player shows subtitles, also the picture subtitles that many IPTV streams have.
- In the player, the banner shows only the program on now and the stream. Press OK again to see the full description and what is next.
- In the player, Right no longer closes the player when the other stream does not work. The player tries the next stream, also the ones before it.
- In **Stremio add-ons**, select an add-on and then **Move up** or **Move down** to change the order. In the TV app and the IPTV app, the rows of the first add-on show first.
- The rows of a large IPTV add-on no longer stop the other apps. Before, while Piume loaded them, no app showed its rows.
- Piume keeps the rows of an add-on. When you go back to its tile, they show at once. Before, Piume loaded them again each time.
- Rows far down get their cards when you come near them. With many categories, the home screen stays smooth.
- Piume reads each add-on with fewer requests and keeps less on the TV.
- Logos and what is on come from the add-on first. Piume uses the logos from iptv-org and your TV guide only when the add-on has none, or when its logo does not load.
- In the player, CH+ and CH- (or Up and Down) go to the next and previous channel of the row. You can also type the channel number, or press the Last channel key.
- In the player, Left and Right change to another stream of the same channel. A stream that stops or does not start goes to the next stream automatically.
- In the player, OK or Info shows the channel's logo, its number in the row, the time, the program on now with a progress bar, what is next and the stream.
- The channel you watched last shows in **Continue Playing**. Select the tile of an add-on (or the IPTV app) to watch it again.
- Search finds the channels of the add-ons too, in the same row as the TV channels. It works also without a TMDB key.
- Hold OK on a channel of an add-on and select **Details** to see what the add-on tells about it.
- The row **Continue Watching** is now called **Continue Playing**, because it also shows music and other things that play.
- Piume settings have a new section, **Stremio add-ons**. Select **Add an add-on** and type the address of the add-on's manifest. You can also paste it on your phone.
- The TV channels of an add-on show as rows. The first row has all the channels. Then each category has a row of its own.
- Select **TV channels** to choose where the rows show: **In the TV app**, **In an IPTV app** or **An app per add-on**. Without a TV app, they show in the IPTV app.
- An app per add-on has the add-on's name and logo, from its manifest.
- Select a channel to play it in the Piume player. If a stream does not play, the player tries the next stream.
- The cards show the program on now, if the add-on gives it.
- Piume reads the channels of each add-on again every 15 minutes.
- The backup includes the add-ons.
- Piume is larger: about 1.2 MB. The player needs the extra space.

## 4.0.0-beta.6

- This version is a beta. To get betas as updates, turn on **Piume settings → Updates → Receive betas**.
- The player banner has the buttons **Audio**, **Subtitles** and **Stream**. While the banner shows, press Left or Right to go to them, then OK to open the list and choose. When the banner is not shown, Left and Right change the stream as before.
- Hold OK (or press Menu) to see the audio tracks and the subtitles together. The banner shows which ones play. Piume remembers the languages you choose for the next channels. The audio and subtitles keys of the remote also work.
- The player shows subtitles, also the picture subtitles that many IPTV streams have.
- In the player, the banner shows only the program on now and the stream. Press OK again to see the full description and what is next.
- In the player, Right no longer closes the player when the other stream does not work. The player tries the next stream, also the ones before it.
- In **Stremio add-ons**, select an add-on and then **Move up** or **Move down** to change the order. In the TV app and the IPTV app, the rows of the first add-on show first.
- The rows of a large IPTV add-on no longer stop the other apps. Before, while Piume loaded them, no app showed its rows.
- Piume keeps the rows of an add-on. When you go back to its tile, they show at once. Before, Piume loaded them again each time.
- Rows far down get their cards when you come near them. With many categories, the home screen stays smooth.
- Piume reads each add-on with fewer requests and keeps less on the TV.
- Logos and what is on come from the add-on first. Piume uses the logos from iptv-org and your TV guide only when the add-on has none, or when its logo does not load.
- In the player, CH+ and CH- (or Up and Down) go to the next and previous channel of the row. You can also type the channel number, or press the Last channel key.
- In the player, Left and Right change to another stream of the same channel. A stream that stops or does not start goes to the next stream automatically.
- In the player, OK or Info shows the channel's logo, its number in the row, the time, the program on now with a progress bar, what is next and the stream.
- The channel you watched last shows in **Continue Playing**. Select the tile of an add-on (or the IPTV app) to watch it again.
- Search finds the channels of the add-ons too, in the same row as the TV channels. It works also without a TMDB key.
- Hold OK on a channel of an add-on and select **Details** to see what the add-on tells about it.
- The row **Continue Watching** is now called **Continue Playing**, because it also shows music and other things that play.
- Piume settings have a new section, **Stremio add-ons**. Select **Add an add-on** and type the address of the add-on's manifest. You can also paste it on your phone.
- The TV channels of an add-on show as rows. The first row has all the channels. Then each category has a row of its own.
- Select **TV channels** to choose where the rows show: **In the TV app**, **In an IPTV app** or **An app per add-on**. Without a TV app, they show in the IPTV app.
- An app per add-on has the add-on's name and logo, from its manifest.
- Select a channel to play it in the Piume player. If a stream does not play, the player tries the next stream.
- The cards show the program on now, if the add-on gives it.
- Piume reads the channels of each add-on again every 15 minutes.
- The backup includes the add-ons.
- Piume is larger: about 1.2 MB. The player needs the extra space.

## 4.0.0-beta.5

- This version is a beta. To get betas as updates, turn on **Piume settings → Updates → Receive betas**.
- In the player, the banner shows only the program on now and the stream. Press OK again to see the full description and what is next.
- In the player, Right no longer closes the player when the other stream does not work. The player tries the next stream, also the ones before it.
- In **Stremio add-ons**, select an add-on and then **Move up** or **Move down** to change the order. In the TV app and the IPTV app, the rows of the first add-on show first.
- The rows of a large IPTV add-on no longer stop the other apps. Before, while Piume loaded them, no app showed its rows.
- Piume keeps the rows of an add-on. When you go back to its tile, they show at once. Before, Piume loaded them again each time.
- Rows far down get their cards when you come near them. With many categories, the home screen stays smooth.
- Piume reads each add-on with fewer requests and keeps less on the TV.
- Logos and what is on come from the add-on first. Piume uses the logos from iptv-org and your TV guide only when the add-on has none, or when its logo does not load.
- In the player, CH+ and CH- (or Up and Down) go to the next and previous channel of the row. You can also type the channel number, or press the Last channel key.
- In the player, Left and Right change to another stream of the same channel. A stream that stops or does not start goes to the next stream automatically.
- In the player, OK or Info shows the channel's logo, its number in the row, the time, the program on now with a progress bar, what is next and the stream.
- The channel you watched last shows in **Continue Playing**. Select the tile of an add-on (or the IPTV app) to watch it again.
- Search finds the channels of the add-ons too, in the same row as the TV channels. It works also without a TMDB key.
- Hold OK on a channel of an add-on and select **Details** to see what the add-on tells about it.
- The row **Continue Watching** is now called **Continue Playing**, because it also shows music and other things that play.
- Piume settings have a new section, **Stremio add-ons**. Select **Add an add-on** and type the address of the add-on's manifest. You can also paste it on your phone.
- The TV channels of an add-on show as rows. The first row has all the channels. Then each category has a row of its own.
- Select **TV channels** to choose where the rows show: **In the TV app**, **In an IPTV app** or **An app per add-on**. Without a TV app, they show in the IPTV app.
- An app per add-on has the add-on's name and logo, from its manifest.
- Select a channel to play it in the Piume player. If a stream does not play, the player tries the next stream.
- The cards show the program on now, if the add-on gives it.
- Piume reads the channels of each add-on again every 15 minutes.
- The backup includes the add-ons.
- Piume is larger: about 1.2 MB. The player needs the extra space.

## 4.0.0-beta.4

- This version is a beta. To get betas as updates, turn on **Piume settings → Updates → Receive betas**.
- The rows of a large IPTV add-on no longer stop the other apps. Before, while Piume loaded them, no app showed its rows.
- Piume keeps the rows of an add-on. When you go back to its tile, they show at once. Before, Piume loaded them again each time.
- Rows far down get their cards when you come near them. With many categories, the home screen stays smooth.
- Piume reads each add-on with fewer requests and keeps less on the TV.
- Logos and what is on come from the add-on first. Piume uses the logos from iptv-org and your TV guide only when the add-on has none, or when its logo does not load.
- In the player, CH+ and CH- (or Up and Down) go to the next and previous channel of the row. You can also type the channel number, or press the Last channel key.
- In the player, Left and Right change to another stream of the same channel. A stream that stops or does not start goes to the next stream automatically.
- In the player, OK or Info shows the channel's logo, its number in the row, the time, the program on now with a progress bar, what is next and the stream.
- The channel you watched last shows in **Continue Playing**. Select the tile of an add-on (or the IPTV app) to watch it again.
- Search finds the channels of the add-ons too, in the same row as the TV channels. It works also without a TMDB key.
- Hold OK on a channel of an add-on and select **Details** to see what the add-on tells about it.
- The row **Continue Watching** is now called **Continue Playing**, because it also shows music and other things that play.
- Piume settings have a new section, **Stremio add-ons**. Select **Add an add-on** and type the address of the add-on's manifest. You can also paste it on your phone.
- The TV channels of an add-on show as rows. The first row has all the channels. Then each category has a row of its own.
- Select **TV channels** to choose where the rows show: **In the TV app**, **In an IPTV app** or **An app per add-on**. Without a TV app, they show in the IPTV app.
- An app per add-on has the add-on's name and logo, from its manifest.
- Select a channel to play it in the Piume player. If a stream does not play, the player tries the next stream.
- The cards show the program on now, if the add-on gives it.
- Piume reads the channels of each add-on again every 15 minutes.
- The backup includes the add-ons.
- Piume is larger: about 1.2 MB. The player needs the extra space.

## 4.0.0-beta.3

- This version is a beta. To get betas as updates, turn on **Piume settings → Updates → Receive betas**.
- Logos and what is on come from the add-on first. Piume uses the logos from iptv-org and your TV guide only when the add-on has none, or when its logo does not load.
- In the player, CH+ and CH- (or Up and Down) go to the next and previous channel of the row. You can also type the channel number, or press the Last channel key.
- In the player, Left and Right change to another stream of the same channel. A stream that stops or does not start goes to the next stream automatically.
- In the player, OK or Info shows the channel's logo, its number in the row, the time, the program on now with a progress bar, what is next and the stream.
- The channel you watched last shows in **Continue Playing**. Select the tile of an add-on (or the IPTV app) to watch it again.
- Search finds the channels of the add-ons too, in the same row as the TV channels. It works also without a TMDB key.
- Hold OK on a channel of an add-on and select **Details** to see what the add-on tells about it.
- The row **Continue Watching** is now called **Continue Playing**, because it also shows music and other things that play.
- Piume settings have a new section, **Stremio add-ons**. Select **Add an add-on** and type the address of the add-on's manifest. You can also paste it on your phone.
- The TV channels of an add-on show as rows. The first row has all the channels. Then each category has a row of its own.
- Select **TV channels** to choose where the rows show: **In the TV app**, **In an IPTV app** or **An app per add-on**. Without a TV app, they show in the IPTV app.
- An app per add-on has the add-on's name and logo, from its manifest.
- Select a channel to play it in the Piume player. If a stream does not play, the player tries the next stream.
- The cards show the program on now, if the add-on gives it.
- Piume reads the channels of each add-on again every 15 minutes.
- The backup includes the add-ons.
- Piume is larger: about 1.2 MB. The player needs the extra space.

## 4.0.0-beta.2

- This version is a beta. To get betas as updates, turn on **Piume settings → Updates → Receive betas**.
- Piume settings have a new section, **Stremio add-ons**. Select **Add an add-on** and type the address of the add-on's manifest. You can also paste it on your phone.
- The TV channels of an add-on show as rows. The first row has all the channels. Then each category has a row of its own.
- Select **TV channels** to choose where the rows show: **In the TV app**, **In an IPTV app** or **An app per add-on**. Without a TV app, they show in the IPTV app.
- An app per add-on has the add-on's name and logo, from its manifest.
- Select a channel to play it in the Piume player. If a stream does not play, the player tries the next stream.
- The cards show the program on now, if the add-on gives it.
- Piume reads the channels of each add-on again every 15 minutes.
- The backup includes the add-ons.
- Piume is larger: about 1.2 MB. The player needs the extra space.

## 4.0.0-beta.1

- This version is a beta. Piume does not offer it as an update. To try it, install ZephyrTV.apk by hand.
- Piume settings have a new section, **Stremio add-ons**. Select **Add an add-on** and type the address of the add-on's manifest. You can also paste it on your phone.
- The TV channels of an add-on show as rows. The first row has all the channels. Then each category has a row of its own.
- Select **TV channels** to choose where the rows show: **In the TV app**, **In an IPTV app** or **An app per add-on**. Without a TV app, they show in the IPTV app.
- An app per add-on has the add-on's name and logo, from its manifest.
- Select a channel to play it in the Piume player. If a stream does not play, the player tries the next stream.
- The cards show the program on now, if the add-on gives it.
- Piume reads the channels of each add-on again every 15 minutes.
- The backup includes the add-ons.
- Piume is larger: about 1.2 MB. The player needs the extra space.

## 3.1.1

- **Piume settings → Updates** has a new option, **Receive betas**. Turn it on to get the beta versions too. A beta has new functions that are not fully tested yet.
- Piume now knows that a beta comes before its final version. After a beta, Piume offers the final version when it is available.

## 3.1

- The settings section **Continue Watching** is now called **Content**.
- Hold OK on a card: **Remove from this section** replaces **Remove from Continue Watching**, because it works in every section. After it, the same section shows again. Before, the home screen went back to Continue Watching.
- Hold OK on a TV channel and select **Details** to see its page: the logo, the program on now with its time and description, what is next, and **Watch on TV**. It is the same page that search shows.
- In **All apps**, an app in the first or last column shows all of its tile when it has the focus. Before, its edge was cut.
- Piume settings have a new section, **TV & IPTV**. It has the TV inputs, the channel logos and the TV guide. Before, they were in **Favourites** and **Continue Watching**.
- What is playing now shows in the **Continue Watching** row, before the shows. It is no longer a row of its own.
- Hold OK on a playing item and select **Close** to stop it and remove it from the row. It comes back when it plays again.
- A track that stays paused for more than 6 hours goes from the row automatically.
- On Android 8.0, Piume no longer stops when it checks if it can see what is playing.

## 3.0.6

- **Playing now** changes when the track changes, also with apps like Spotify that do not tell other apps about it.

## 3.0.5

- The first row of **Play queue** is called **Playing now** again. Before, it was sometimes called **Continue Watching**.

## 3.0.4

- **Playing now** needs notification access, and only the system can give it. Select **Piume settings → Continue Watching → Show what's playing** to see if Piume has it. If not, the page shows the adb command to run once. The Home button setup shows it too.
- Pictures that are not wide, like the square Spotify covers, show whole on a blur of themselves and fill the card.
- In Piume settings, the TV inputs options say **Favourites** like the rest.

## 3.0.3

- The TV inputs button in the top bar shows a green dot when at least one input has an active device.

## 3.0.2

- In the TV inputs menu, only inputs with an active device or signal show the green dot.
- Fix selected row icon visibility in the TV inputs menu.
- New option to show connected TV inputs in your Favourites even in menu mode (**Piume settings → Favourites → Show connected inputs in Favourites**).

## 3.0.1

- Choose how to show TV inputs: as a menu in the top bar or as tiles in your Favourites (**Piume settings → Favourites → TV inputs**).
- TV inputs show dedicated brand marks for PlayStation, Xbox, Nintendo Switch, Apple TV, set-top boxes, and media players.
- The TV inputs popup menu now matches the current theme and has smoked glass styling in the Glass theme.
- Fixed the updates page staying stuck until reopened when a new version is found.
- The TV guide cache now stays for up to 24 hours between refreshes.

## 3.0.0

- The first tile is now **Play queue**. Its first row, **Playing now**, shows what plays now in any app, like Spotify or YouTube, with the art and the progress. Select a card to open that app. **Continue Watching** comes under it.
- The apps row is now called **Favourites**, in the home screen and in Piume settings.
- Piume is now in Spanish and in French.
- The network icon shows a red dot when there is no internet.
- The Piume settings icon shows a red dot only when an update is ready. The dot also shows on **System** and on **Updates**, so it leads you to the update.
- Some Italian texts are corrected.

## 2.9.4

- The green dots of the TV inputs show only the inputs with a device connected. Piume reads the state from Android. On Sony TVs, Android marks all HDMI inputs as connected, so Piume reads the state from the Sony inputs app instead. On other TVs, the dots are as correct as the state that the TV gives to Android.

## 2.9.3

- In the TV inputs menu, a green dot shows next to each input with a device that is connected and on.
- On the TV channel cards, a long program title scrolls when the card has the focus.

## 2.9.2

- The TV inputs button in the top bar shows a green dot when a device on HDMI is connected and on.

## 2.9.1

- The TV channels show at once, with their names and numbers. The logos come one by one as they load, and the program that is on now comes last.

## 2.9

- Spotlight can show more TMDB lists: trending this week, popular, top rated, films now in cinemas, films coming soon and series on the air. Select **Piume settings → TMDB Spotlight → Spotlight shows**.
- **My TMDB list** is selected only after you set a list. If you do not set one, Spotlight keeps what it showed before.

## 2.8.2

- Search results show at once. Their covers with the title come a moment later, in their place.
- The rows show 10 cards at a time. When you move near the end of a row, the next 10 cards come.
- The TV app shows all the channels, not only the first 30.
- Piume keeps the channel logos on the TV. It downloads them again only each month, or when you select **Update the channel logos**.

## 2.8.1

- Search results show in three rows: films, series, then TV channels. Each card shows the year and the genre.

## 2.8

- Search also finds the TV channels, by name or by number. They show in a row of their own, after the films and series.
- Press OK on a channel to see its page: the logo, the program that is on now with its time and description, and the next program. Select **Watch on TV** to open the channel.

## 2.7.2

- Piume also finds channels in a TV guide by their guide ID, like "Rai1.it" or "Canale.5.it".

## 2.7.1

- Piume finds more channels in TV guides that put the country before the name, like "IT - Canale 5".
- When a TV guide has no programs for today, Piume tells you that the guide is not up to date.

## 2.7

- The TV channel cards can show the program that is on now from a TV guide on the internet. Many TVs do not let apps read their own guide.
- To set the guide, select **Piume settings → Continue Watching → TV guide (XMLTV)**. Type the address of a guide in XMLTV format, or paste it on your phone with the QR code. Piume downloads the guide two times each day.

## 2.6.3

- More channel logos load, for example Rete 4 and Italia 1. Piume now says who it is when it downloads pictures.

## 2.6.2

- Small changes to help find problems with the TV guide.

## 2.6.1

- The program that is on now shows on the TV channel cards. In 2.6 the TV did not give it to Piume.

## 2.6

- The TV channel cards show the program that is on now, after the channel number. The bar under the card shows how far into the program you are. The guide comes from the TV.
- Channels that the TV lists two times show one time only.
- More channels get their logo. Piume finds names like "TELEAMBIENTE" for "TeleAmbiente TV" and "Mediaset Italia2" for "Italia 2". It also uses the logos that iptv-org has only as SVG on Wikimedia.
- When you go back from an app, the home screen shows where you left it. The Home key still goes back to the start of the apps row.

## 2.5.1

- The blurred background of the channel cards and of the search results is smoother.

## 2.5

- The TV channel cards show the logo of the channel, large in the middle on a blur of itself. The name and the number of the channel are under the card.
- When the TV has no logo for a channel, Piume gets it from iptv-org, a public list of TV channels. Piume downloads the list for your country the first time and then each month.
- To turn this off, select **Piume settings → Continue Watching → Channel logos (iptv-org)**. To get the latest logos now, select **Update the channel logos**.

## 2.4.13

- Search results without a picture on TMDB now show the poster or the name of the title. Before, their card was empty.

## 2.4.12

- Every search result fills its card with a picture. When TMDB has no wide picture, the card shows the poster on a blur of itself. When TMDB has no picture at all, the card shows the logo or the name of the title on a colour.
- The arrows of the rows are level with the middle of the tiles and the cards.

## 2.4.11

- The arrows at the sides of the rows and of Spotlight are smaller.
- When you go down from the apps row to the recommendations, the arrows of the apps row go away.
- The Piume settings pages show only the arrow at the bottom, while there are more items below. The arrow at the top is gone.

## 2.4.10

- In Piume settings, each section shows an arrow instead of a value. The arrow tells you that the section opens a page.

## 2.4.9

- Arrows show at the sides of the apps row and of the recommendation rows when there are more items that way. They show only on the row that has the focus.
- The Spotlight arrows show only when Spotlight has the focus.
- An arrow shows at the bottom of the Piume settings pages when the page has more items below.
- In the Glass theme, the edges of the cards and of the Spotlight buttons are thinner and softer.
- In the Glass theme, the side page (Piume settings, search, the page of a result) is smoked glass over the home screen.
- On the page of a search result, the first item stays in full view when you go back up to it.

## 2.4.8

- On the page of a search result, the description shows again when you go back up to the first item.
- The description lines up with the title of the page.

## 2.4.7

- The cover on the page of a search result now reaches the edges of the page and the top of the screen.

## 2.4.6

- On the page of a search result, the cover is at the very top, above the title. It fills the full width of the page.

## 2.4.5

- The page of a search result shows its wide cover at the top, with the text under it.
- Each app on that page shows its icon next to its name.

## 2.4.4

- Search results are wide covers with the title on them, in the language that you set for TMDB, or else in English. When TMDB has no such cover, the card shows the logo of the title on the picture.
- Pictures in the recommendations, like the YouTube ones, fill the card. They have no black bars.

## 2.4.3

- **YouTube trailer** is the first button in Spotlight and the first item on the page of a search result.

## 2.4.2

- When the Spotlight title has the focus, a soft band goes across the full screen behind it. It has no border.
- The Spotlight description uses all the width of the screen.

## 2.4.1

- The keyboard closes when you search, and when you close a page of Piume settings.

## 2.4

- Search results no longer replace Spotlight. A **Results** tile shows after **Continue Watching**, with the results as cards under the apps row.
- Press OK on a result to see its description, the YouTube trailer and the apps that have it.
- Press Back, or hold OK on the **Results** tile, to close the search.
- **Say it** listens in the search page. The words show in the search box while you speak. The first time, allow Piume to use the microphone.
- In the search page, Down goes from the search box to **Say it**.
- The Spotlight title shows a soft panel when it has the focus.
- The pages that open on your phone from a QR code show the name of the TV at the bottom.

## 2.3

- The top bar has a **Search** button with a magnifying glass. Type a title with the remote, say it, or type it on your phone with the QR code.
- Search finds films and series on TMDB. Spotlight shows the results, with the description, the trailer and the apps that have the title. Press Back to close the search.
- Hold OK on **Search** to open the voice assistant of the TV.
- When you move along the apps row, empty cards show while the recommendations of the app load. The cards of the previous app do not stay on the screen.
- From the apps row, Up goes to the Spotlight buttons first, then to the title, then to the top bar.

## 2.2

- The new **Glass** theme shows the wallpaper through glossy glass cards. The text is white and easy to read on any photo. Select **Piume settings → Appearance & wallpapers → Theme → Glass**. It uses the dark wallpaper.

## 2.1

- In Piume settings, a long value no longer cuts the name of the setting. The value is shorter instead.
- Each row that an app shows on the home screen is now a section under the apps row. For example, YouTube shows **Recommended** and **Trending** as two rows. Move down to see the next section.
- To select the sections of an app, hold OK on the app and select **Visible sections**.
- The TV app shows all the channels of the TV, from channel 1, in number order. Each tuner is a section. All channel cards have the same design on all TVs.
- On a TV without a tuner, the TV app shows no channels.
- Spotlight does not change the title while the title or its buttons have the focus.
- Press OK on the Spotlight title to show all of a long description. Press OK again to make it short.
- The Spotlight title is a little higher. The space above it and the space below it are the same.
- The first and the last item of a row now show all of their shadow when they have the focus.

## 2.0

- The Spotlight image is clearer. It has a fade only under the apps row. The Spotlight text has no panel behind it. It has the same soft shadow as the clock.
- Spotlight can show your own list from themoviedb.org instead of the trending titles. Make a public list there, then select **Piume settings → TMDB Spotlight → My TMDB list** and paste its link on your phone.
- The Gallery screensaver can show the Spotlight trending images, with the title, the year and the genre. Select **Piume settings → Screensaver → Screensaver → Spotlight trending (TMDB)**.
- The top bar has a voice search button. It opens the voice search of the TV.
- You can show the clock in 24-hour or 12-hour format. Select **Piume settings → Appearance & wallpapers → Clock**.
- **Night mode** makes the home screen darker and stops Spotlight between the hours you choose. Turn it on in **Piume settings → Appearance & wallpapers → Night mode**.
- You can save a backup of your Piume settings on your phone and restore it later. Select **Piume settings → System → Backup and restore**. The backup has your TMDB key, but not your photos or the lock PIN.

## 1.5

- Spotlight keeps its images on the TV. It downloads each image one time, not each time it shows the title.
- Spotlight gets the next image before it shows it. The next title appears without a wait.
- Spotlight shows the trending titles in a random order.
- Spotlight stops after 15 minutes without a key press. Press a key to start it again.
- Security: other apps cannot make Piume start their apps through the update screen.
- Security: a card in Continue Watching can only open the app that added it.
- Security: Android no longer copies Piume settings and your TMDB key to backups.
- You can enter your TMDB API key from your phone. Select **Piume settings → TMDB Spotlight → TMDB API Key → Enter from your phone**, then scan the code. Piume checks the key with TMDB.
- Security: the phone code for wallpapers and the TMDB key is now long and random. Other people on your Wi-Fi cannot guess it.
- The phone pages are in the language of the TV.
- Spotlight shows a streaming service only if the title is on it in your country. Nuvio, Stremio and YouTube trailer always show. To show all the services, turn off **Piume settings → TMDB Spotlight → Only services that have the title**.
- **Piume settings → System → Recent problems** shows the last things that did not work, for example a failed download. You can read them on your phone too.
- The automatic theme waits until you stop using the TV before it changes.
- Updates and weather downloads no longer slow down the rows.

## 1.4

- Plume Launcher is now Piume, a fork by mccoy88f. Piume installs next to Plume and updates from its own releases.
- You can set the weather location by hand. Select **Piume settings → Appearance & wallpapers → Weather location**.
- **Piume settings → System → Home button** is now a switch. Use it to turn the Home button on or off.
- All the text in Piume is now in one file. This makes translation easier.
- Piume is now in Italian. It uses the language of the TV.
- A guided setup makes the Home button open Piume. To do it again, select **Piume settings → System → Set up Home button**.
- A red dot on the Piume settings icon tells you about a new update or new update notes.
- **Piume settings → System → Updates** shows what is new in this version.
- You can put a short app row on the left, in the centre or on the right. Select **Piume settings → Apps row → App row position**.
- Piume settings are now in groups. Select a group to see its settings.
- The top bar has a TV inputs button. Use it to change to an HDMI input.
- **TMDB Spotlight** shows trending films and series above the apps row. Add your TMDB API key in **Piume settings → TMDB Spotlight**.
- Spotlight goes to the next title every 5 seconds. Select **Piume settings → TMDB Spotlight → Next title every** to change the time.
- Use ◀ and ▶ on Spotlight to go to the previous or next title.
- Select an app under Spotlight to open the title in that app. Nuvio and Stremio open the title page.
- **YouTube trailer** under Spotlight plays the trailer from TMDB in your TMDB language. If TMDB has no trailer, it searches YouTube.
- Focused items are easier to see in the light theme and in the dark theme.
- An app with no recommendations shows nothing under the apps row.
- Recommended TV channels are in channel number order.
- Channel cards from a TV app show all of the card. The name on the card does not touch the border.
- When the focused item is below the bottom of the screen, the home screen moves up to show it.
- The TMDB Spotlight image is easier to see. It has less shade at the top and at the bottom.
- Fix: on Android 8.0 and 8.1, the home screen closed when it started.
# Plume Launcher releases

These are the releases of Plume Launcher by aradhyas8, before the fork.

## 1.3

- You can use a folder of photos as your wallpaper. The folder can be on the TV or on a USB drive. Select **Plume settings → Folder photo changes** to set how often the photo changes.
- **Photo fade** removes the dark area at the bottom of your photos.
- You can use your photos as the screensaver. Select **Plume settings → Screensaver → Your photos**.
- **Lock layout** keeps the home screen safe from changes. Set a 4-digit PIN in **Plume settings → Lock layout**. Apps still open without the PIN.
- Hold OK on an app to show **Move**, **Remove from row** and **App info**.
- Hold OK on a Continue Watching card to show **Remove** and **Open app**.
- Continue Watching shows a maximum of three shows from each app.
- **Launcher settings** is now **Plume settings**. Back goes up one page.
- **Remove a photo…** deletes wallpapers that you uploaded.
- The Home button switch opens the correct settings screen on more TVs.

## 1.2.1

- Fix: with **Icon style → Colour**, some app icons stayed grey until Plume started again.

## 1.2

- Plume updates itself. It looks for a new version one time each day. Select **Plume settings → Updates** to install it.
- You can hide apps from the home row. Select **Plume settings → Apps in row**. Hidden apps stay in All apps.
- **App names** shows app names below the tiles: on focus, always or never.
- **Icon style → Colour** shows each logo in the colour of its brand.
- You can add wallpapers from your phone. Select **Add from phone…** in a wallpaper list, then scan the QR code.
- Fix: green areas no longer show in the sky of wallpapers.

## 1.1

- The APK is now 0.4 MB. It was 5.1 MB.
- The Gallery screensaver paintings are now a 4.7 MB download. Select **Plume settings → Screensaver → Gallery** to get them.
- Plume deletes the paintings when you select a different screensaver.
- Fix: Plume did not always find its Home button service.

## 1.0

- First release.
