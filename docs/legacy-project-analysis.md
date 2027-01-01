# Mallakhamb India legacy project analysis

Inspected source: `/Users/rahuldhanawade/Projects/mallakhambindia`  
Modernization target: `/Users/rahuldhanawade/Projects/mallakhambindia_new`

This report records the source of truth before migration. The legacy directory was inspected read only and is retained intact.

## Project inventory

| Area | Legacy contents |
| --- | --- |
| Build | Groovy Gradle; AGP 8.2.2; Gradle 8.9; compile/target SDK 35; min SDK 21; Java 17; app version 3.1 |
| Application package | `com.rahuldhanawade.www.amarproject` |
| Activities | SplashActivity, LoginActivity, HomeActivity, TeamListActivity, TeamDetails, ScoreForm, ScoreResultActivity |
| Adapters and models | AgeTeamsAdapter/AgeTeamsPOJO, TeamPlayersAdapter/TeamPlayersPOJO |
| Helpers | RestClient, UtilitySharedPreferences, CommonMethods, MyValidator, LoadingDialog |
| Layouts | 20 XML layouts, listed in the screen mapping below |
| Menus | activity_home_drawer, menu_main, search_inspections |
| Values | colors, strings, styles, day/night themes, launcher background |
| Fonts | Calibri regular TTF |
| Drawables | 31 XML drawables in drawable; 9 XML drawables and 5 raster assets in drawable-v24; GIF logo |
| Launcher art | five density buckets of launcher and circular launcher PNGs, plus play-store image |
| Persistence | private SharedPreferences via UtilitySharedPreferences; no Room/SQLite database found |
| Tests | default example unit and instrumented tests only |

## Screen mapping

| Legacy Screen | Original Layout | Drawables | New Compose Screen |
| --- | --- | --- | --- |
| Splash and launch routing | `activity_splash.xml` | `logo.png`, `gif_logo.gif`, black background | `SplashScreen` (exists; launch/session behavior needs parity review) |
| Login | `activity_login.xml` | `ic_login_hero.xml`, `ic_register_hero.xml`, `ic_man_user.xml`, `ic_lock_outline.xml`, `button_background.xml` | `LoginScreen` (exists; layout and password affordance need parity fixes) |
| Dashboard and drawer | `activity_home.xml`, `app_bar_home.xml`, `home_layout.xml`, `nav_header_home.xml` | `dashboard_background.xml`, table drawables, `ic_power.xml` | `HomeScreen` (exists; dashboard card needs exact table structure and active navigation) |
| Team list | `activity_team_list.xml`, `item_group_list.xml` | `dashboard_background.xml`, `card_corners.xml` | `TeamListScreen` (added; live `get_teams` data and search) |
| Team players/details | `activity_team_details.xml`, `item_player.xml` | `dashboard_background.xml`, `card_corners.xml`, `background_circle.xml` | `TeamDetailsScreen` (added; live `get_team_players` data) |
| Fill/edit player score | `activity_score_form.xml`, `question_list_layout.xml` | `table_drawable.xml`, `table_drawable_orange.xml`, `button_background.xml`, add/remove/mic assets | Missing |
| Score result | `activity_score_result.xml`, `judge_score_list_layout.xml`, `botom_question_list_layout.xml` | table/button drawables, refresh/info assets | Missing |
| Judge score detail sheet | `bottomsheet_judge_score.xml` | table/button drawables | Missing (part of score result flow) |
| Score confirmation/error | `custom_dialog.xml`, `pop_up_error.xml`, `pop_up_recog.xml` | error/info/mic assets | Missing reusable dialog/sheet states |
| Dashboard filter popup | `pop_up_filter_dashboard.xml` | radio selector/selected/normal | No equivalent found |
| Legacy alternate list row | `item_list.xml` | `button_background.xml`, `ic_eye.xml` | No usage found in adapter/activity references |

## Original palette

Values are taken directly from `res/values/colors.xml`; alpha-bearing colors are preserved as written.

| Resource | Hex | Observed role |
| --- | --- | --- |
| `colorPrimary` | `#FF6600` | Brand orange / primary toolbar controls |
| `colorAccent` | `#FF6600` | Accent and controls |
| `themeColor` | `#FF6600` | Brand alias |
| `register_bk_color` | `#FF6600` | Registration background |
| `colorAccentDark` | `#FF4800` | Deeper orange accent |
| `primaryTextColor` | `#FF4800` | Accent text |
| `colorPrimaryDark` | `#000000` | Status/system and dark chrome |
| `black` | `#020000` | App/dark content background |
| `contentTextColor` | `#020000` | Main text |
| `white` | `#FFFFFF` | Text and surfaces |
| `login_bk_color` | `#FFFFFF` | Login background |
| `red_pink` | `#C1F44336` | Error-like semi-transparent red |
| `green` | `#A18BC34A` | Success-like semi-transparent green |

The app's drawable layer adds `#FFFFFF` table fills, orange table fills, and translucent gray/black overlays. No independent secondary brand color is defined. The modern target currently has a default purple Material palette and enables Android dynamic colors; this changes brand colors and must be removed. Dark theme should use the same brand orange with dark neutral surfaces and white text, while the legacy app itself forces light mode.

## Drawable inventory

| Resource(s) | Source appearance/behavior |
| --- | --- |
| `button_background.xml` | Orange rounded rectangle button; inspect source XML for exact radius/insets during Compose component work |
| `button_balck_background.xml` | Black/dark rounded button |
| `card_corners.xml` | Rounded card/container shape with source stroke/fill |
| `dashboard_background.xml` | Near-black page base with light rounded top panel treatment |
| `table_drawable.xml`, `table_drawable_orange.xml` | White and orange table cells with thin dark border and rounded corners |
| `background_circle.xml` | Circular player completion indicator |
| `background_spinner.xml` | Orange bordered spinner container |
| `radio_normal.xml`, `radio_selected.xml`, `radio_selector.xml` | Two-state radio selection asset |
| `text_color.xml` | State list for text colors |
| `ic_eye.xml`, `ic_man_user.xml`, `ic_lock_outline.xml` | Login/user/password vector icons |
| `ic_add.xml`, `ic_remove.xml`, `ic_check.xml`, `ic_arrow_back.xml` | Score form and navigation vector icons |
| `ic_filter.xml`, `ic_info.xml`, `ic_error_new.xml`, `ic_power.xml`, `ic_refresh.xml` | Filter, feedback, logout, refresh vectors |
| `ic_mic.xml`, `ic_mic_round.xml` | Speech input affordances |
| `ic_search_black_24dp.xml` | Search icon |
| `ic_launcher_background.xml`, `ic_launcher_foreground.xml` | Launcher artwork layers |
| `ic_back_img.xml`, `ic_add_img.xml`, `ic_side_bg.xml` | Login/registration/side decorative vectors |
| `ic_login_hero.xml`, `ic_register_hero.xml` | Detailed original login/register hero illustrations (retain, do not approximate) |
| `logo.png`, `app_hq_logo.png`, `mkcp_2021.jpg`, `app_loaders.png`, `gif_logo.gif` | Original raster branding, event image, loader and animated logo |
| density launcher PNGs | Standard and circular launcher icons at mdpi through xxxhdpi; preserve all densities |

Exact drawable geometry is retained in the source assets; Compose recreations should be based on the XML definitions rather than inferred from resource names. Image assets should be copied without recompression.

## Existing workflows and API contracts

Base URL: `https://api.mallakhambcompetition.com/api/`.

| Flow | Legacy behavior / endpoints |
| --- | --- |
| Splash | Waits 5 seconds; if persisted app-active flag is true, closes; if a persisted judge ID exists, opens dashboard; otherwise opens login. Sends POST `appclose` on lifecycle exit. |
| Login | Validates nonblank user ID and password, POST `login`, then GET `get_user?token=...`; persists token, year, competition/user details and opens dashboard. The legacy also persists the password in plaintext SharedPreferences. |
| Dashboard | Re-login with saved credentials to renew token, POST `get_current_competition_type`; shows judge/competition and A/B/C mark thresholds. Drawer supports team list, logout and exit. |
| Team list | Re-login, POST `get_teams`; lists age/team groups and opens selected team details with team ID/status/name/gender/group. |
| Team details | Re-login, POST `get_team_players`; refresh supported. Player click opens score result if a score exists, otherwise score form. Team completion updates via POST `update_team_status`. |
| Score form | POST `get_questions`; supports A/B/C score increments/decrements, question selections, combination/difficulty/execution/originality, comments, and submit. Existing score edits load via POST `get_player_score`; submit via POST `submit_player_score`, then opens result. |
| Score result | Loads player score using POST `get_player_score`, other judge scores via POST `get_judge_player_score`, and questions via POST `get_questions`; displays judge score bottom sheet and supports refresh/edit/back to team. |

All calls are Volley string requests with JSON parsing and form-urlencoded parameters. The precise parameter maps and response parsing remain in the original activity methods and must be ported field-for-field. No endpoint changes are justified by the current inspection. `usesCleartextTraffic=true` is enabled despite the API URL using HTTPS; remove this permissive setting in the target. Logging currently includes request URLs and the new target's OkHttp BODY logger could expose credentials/tokens, so release logging must be disabled and secrets must not be logged.

## Modern target assessment

The target is already a separate Kotlin/Compose project and has Gradle Version Catalog, Hilt, Retrofit, OkHttp, Gson, Coil, Navigation Compose, StateFlow, login and dashboard ViewModels. At inspection it covered only splash/login/home. Its login layout differs from `activity_login.xml`, some password visibility icon behavior is ineffective, and the theme file used incorrect package names and Material default purple/dynamic palettes. Network timeouts and release-safe logging needed attention. Existing uncommitted user changes were present in this directory at inspection; migration work preserves them.

## Known limits at this phase

- No source screenshots or emulator capture from the legacy APK were supplied, so pixel comparison requires rebuilding/running the APK on a device or emulator.
- Full score/team parity requires porting the payload maps and response schemas from the original activities, not just rendering the screen inventory.
- Persisted password behavior is part of legacy session renewal but stores credentials insecurely. A secure migration needs a design decision that preserves automatic reauthentication without retaining plaintext; the existing encrypted storage path should be used if supported by min SDK and dependency policy.
