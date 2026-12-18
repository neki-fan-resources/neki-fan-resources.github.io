package org.skyluc.neki_site.html.page

import org.skyluc.fan_resources.base.Path
import org.skyluc.fan_resources.html as fr
import org.skyluc.html.*
import org.skyluc.neki_site.data.Member
import org.skyluc.neki_site.data.Site
import org.skyluc.neki_site.data.SocialMedia

import Html.*

class BandPage(site: Site) extends MainSitePage {

  import BandPage.*

  override val outputPath: Path = Path("index.html")

  override val pageConfiguration: fr.page.MainSitePageConfiguration =
    MainSitePageConfiguration(
      TitleGenerator.generateTitle("Band"),
      TitleGenerator.generateDescription("Band"),
      "/",
      URL_IMAGE_PATH.toAbsoluteString(),
      true,
    )

  override def mainContent(): Seq[BodyElement[?]] = {
    List(
      div()
        .withClass(CLASS_BAND_NAME)
        .appendElements(
          img().withClass(CLASS_BAND_NAME_LOGO).withSrc(URL_LOGO).withAlt("NEK! logo"),
          div().withClass(CLASS_BAND_NAME_SUBLABEL).appendElements(text(TEXT_SUBLABEL)),
          div()
            .withClass(CLASS_BAND_DESCRIPTION)
            .appendElements(
              p().appendElements(
                text("NEK! is a young Japanese \"slang rock\" band formed in February 2024. The members are Hika (vocals, guitar), Natsu (guitar), Kanade (bass), and Cocoro (drums).")
              ),
              p().appendElements(
                text("During their two years as indie artists, the band was very active, releasing their first single in April 2024, two EPs, and their first full album in November 2025. That period also brought several milestones, including their first Zepp concert at Zepp Shinjuku in August 2025 and their first nationwide tour in early 2026.")
              ),
              p().appendElements(
                text(
                  "In June 2026, NEK! made their major debut under Pony Canyon with the single \"FLiCK\", followed by their major debut EP \"B!NARY\" in September. They ended the year with two big highlights: opening for BAND-MAID at their Nippon Budokan shows and releasing a song written by BAND-MAID's KANAMI and SAIKI."
                )
              ),
              p().appendElements(
                text(
                  "The band is starting their fourth year with another nationwide tour visiting new cities, as well as their first overseas show in Taiwan."
                )
              ),
            ),
        ),
      bandPanel2(),
      div().withClass(CLASS_BAND_SOCIALS).appendElements(socials(site.band.socialMedia)*),
    )
  }

  private def bandPanel2(): Div = {
    val members =
      Seq(
        memberDivs2("kanade", site.band.members.kanade),
        memberDivs2("hika", site.band.members.hika),
        memberDivs2("cocoro", site.band.members.cocoro),
        memberDivs2("natsu", site.band.members.natsu),
      ).flatten
    val central =
      div()
        .withClass(CLASS_BAND_PANEL2_CENTRAL)
        .withClass(CLASS_BAND_PANEL2_SECTION)
        .appendElements(
          img().withSrc("/asset/image/site/band.png")
        )
    div()
      .withClass(CLASS_BAND_PANEL2)
      .appendElements(central)
      .appendElements(members*)
  }

  private def memberDivs2(id: String, member: Member): Seq[Div] = {
    Seq(
      div()
        .withClass(CLASS_BAND_PANEL2_MEMBER_ + id)
        .withClass(CLASS_BAND_PANEL2_SECTION)
        .appendElements(
          img().withSrc("/asset/image/site/visual-" + id + ".png")
        ),
      div()
        .withClass(CLASS_BAND_PANEL2_MEMBER_ + id)
        .withClass(CLASS_BAND_PANEL2_MEMBER_INFO)
        .withClass(CLASS_BAND_PANEL2_MEMBER_INFO_HIDDEN)
        .withOnClick(toggleClassCode(member.id))
        .appendElements(
          socials(member.socialMedia)*
        ),
      div()
        .withClass(CLASS_BAND_PANEL2_MEMBER_ + id)
        .withClass(CLASS_BAND_PANEL2_MEMBER_SUMMARY)
        .appendElements(
          div()
            .withClass(CLASS_BAND_PANEL2_MEMBER_SUMMARY_NAME)
            .appendElements(text(member.name)),
          div()
            .withClass(CLASS_BAND_PANEL2_MEMBER_SUMMARY_ROLE)
            .appendElements(text(member.role)),
        )
        .withOnClick(toggleClassCode(member.id)),
    )
  }

  private def toggleClassCode(selector: String): String =
    s"""toggleClass('$CLASS_BAND_PANEL2_MEMBER_$selector','$CLASS_BAND_PANEL2_MEMBER_INFO_HIDDEN')"""

  private def socials(socialMedia: SocialMedia): List[BodyElement[?]] = {
    List(
      socialMedia.instagram.map { handle =>
        fr.component.SocialMediaCard.generateInstagram(handle)
      },
      socialMedia.youtube.map { handle =>
        fr.component.SocialMediaCard.generateYouTube(handle)
      },
      socialMedia.tiktok.map { handle =>
        fr.component.SocialMediaCard.generateTikTok(handle)
      },
      socialMedia.x.map { handle => fr.component.SocialMediaCard.generateX(handle) },
    ).flatten
  }

}

object BandPage {

  private val CLASS_BAND_NAME = "band-name"
  private val CLASS_BAND_NAME_LOGO = "band-name-logo"
  private val CLASS_BAND_NAME_SUBLABEL = "band-name-sublabel"
  private val CLASS_BAND_DESCRIPTION = "band-description"

  private val CLASS_BAND_PANEL2 = "band-panel2"
  private val CLASS_BAND_PANEL2_SECTION = "band-panel2-section"
  private val CLASS_BAND_PANEL2_CENTRAL = "band-panel2-central"
  private val CLASS_BAND_PANEL2_MEMBER_ = "band-panel2-member-"
  private val CLASS_BAND_PANEL2_MEMBER_INFO_HIDDEN = "band-panel2-member-info-hidden"
  private val CLASS_BAND_PANEL2_MEMBER_INFO = "band-panel2-member-info"
  private val CLASS_BAND_PANEL2_MEMBER_SUMMARY = "band-panel2-member-summary"
  private val CLASS_BAND_PANEL2_MEMBER_SUMMARY_NAME = "band-panel2-member-summary-name"
  private val CLASS_BAND_PANEL2_MEMBER_SUMMARY_ROLE = "band-panel2-member-summary-role"

  private val CLASS_BAND_SOCIALS = "band-socials"

  private val TEXT_SUBLABEL = """Read as "Neki""""

  private val URL_IMAGE_PATH = Path("asset", "image", "site", "band.png")

  private val URL_LOGO = Path("asset", "image", "logo", "neki-2026.svg").toAbsoluteString()

  def pagesFor(site: Site, generator: fr.compileddata.CompiledDataGenerator): Seq[fr.page.MainSitePage] = {

    Seq(
      BandPage(site)
    )
  }
}
