<script setup>
const vips = [
  {
    id: 1,
    name: '普通会员',
    price: '35',
    limit: 1,
    disable: ['vip1', 'vip2', "vip3"],
    colorClass: [],
    desc: ['少儿编程基础课程免费学习', '线下老师一对一指导', '免费使用少儿编程开发器件', '全天候在线咨询服务', '更多在线直播课程']
  }, {
    id: 2,
    name: '黄金会员',
    price: '100',
    limit: 1,
    disable: ['vip2', "vip3"],
    colorClass: ['two'],
    desc: [
      '少儿编程全套课程免费学习', '线下老师一对一指导', '免费使用少儿编程开发器件', '全天候在线咨询服务', '更多在线直播课程',
      '每周一次家庭教育服务', '周一到周五放学托管服务'
    ]
  }
]
</script>

<template>
  <div>
    <div class="hero-area-2">
      <!-- Shape -->
      <div class="hero-2-curbe-shape">
        <img alt="" src="/img/bg-img/hero-2-shape.png">
      </div>
      <div class="hero-2-shape-1 wow fadeInDown" data-wow-delay="900ms"
           style="visibility: visible; animation-delay: 900ms; animation-name: fadeInDown;">
        <img alt="" src="/img/bg-img/home-2/shape-1.png">
      </div>

      <div class="hero-2-shape-2">
        <img alt="" src="/img/bg-img/home-2/shape-2.png">
      </div>

      <div class="hero-2-shape-3">
        <img alt="" src="/img/bg-img/home-2/shape-4.png">
      </div>

      <div class="container h-100">
        <div class="row h-100 align-items-center justify-content-between">
          <div class="col-lg-5">
            <!-- Content text -->
            <div class="hero-content-text">
              <h6 class="wow fadeInUp" data-wow-delay="500ms"
                  style="visibility: visible; animation-delay: 500ms; animation-name: fadeInUp;"><i
                  class="icon-icon_document_alt"></i>
                欢迎来到</h6>
              <h2 class="wow fadeInUp" data-wow-delay="900ms"
                  style="visibility: visible; animation-delay: 900ms; animation-name: fadeInUp;">{{ $t('system.name') }}
              </h2>
              <div class="hero-btn-area mt-5 wow fadeInUp" data-wow-delay="1300ms"
                   style="visibility: visible; animation-delay: 1300ms; animation-name: fadeInUp;">
                <a class="btn-1" href="about">了解更多 <span class="icon-right-arrow-11"></span></a>
              </div>
            </div>
          </div>
          <div class="col-lg-7">
            <div class="welcome-img-2 text-center relative">
              <img alt="" class="wel-img-2 wow fadeInUp" data-wow-delay="500ms" src="/img/bg-img/hero-2.png"
                   style="visibility: visible; animation-delay: 500ms; animation-name: fadeInUp;">
              <div class="shape-box">
                <img alt="" src="/img/bg-img/home-2/shape-5.png">
              </div>
              <div class="bag-shape wow fadeInLeft" data-wow-delay="1000ms"
                   style="visibility: visible; animation-delay: 1000ms; animation-name: fadeInLeft;">
                <img alt="" src="/img/bg-img/home-2/shape-3.png">
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    <div class="care-program-area">
      <div class="container">
        <div class="row justify-content-center">
          <!-- title -->
          <div class="col-lg-6">
            <div class="section-title-area text-center wow fadeInDown" data-wow-delay="500ms"
                 style="visibility: visible; animation-delay: 500ms; animation-name: fadeInDown;">
              <h6>能学到什么？</h6>
              <h2 class="mb-0">少儿编程课程安排</h2>
            </div>
          </div>
        </div>

        <div class="row">
          <!-- Single Card -->
          <div class="col-md-6 col-lg-4">
            <div class="single-care-card relative text-center wow fadeInLeft" data-wow-delay="700ms"
                 style="visibility: visible; animation-delay: 700ms; animation-name: fadeInLeft;">
              <div class="care-shape wow fadeInDown" data-wow-delay="1400ms"
                   style="visibility: visible; animation-delay: 1400ms; animation-name: fadeInDown;">
                <img alt="" src="/img/bg-img/home-2/care-shap.png">
              </div>
              <div class="care-card-img-content">
                <div class="care-img">
                  <img alt="" src="/img/bg-img/care-1.jpeg.jpg">
                </div>

                <div class="care-content-text">
                  <h4>图形化编程启蒙</h4>
                  <p>
                    通过拖拽积木的方式学习编程思维，适合零基础的孩子入门，培养逻辑思维能力和创造力</p>
                  <div class="care-count-info">
                    <p class="mb-0"><span>课时:</span> 约15课时</p>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- Single Card -->
          <div class="col-md-6 col-lg-4">
            <div class="single-care-card relative text-center wow fadeInLeft" data-wow-delay="900ms"
                 style="visibility: visible; animation-delay: 900ms; animation-name: fadeInLeft;">
              <div class="care-shape wow fadeInDown" data-wow-delay="1400ms"
                   style="visibility: visible; animation-delay: 1400ms; animation-name: fadeInDown;">
                <img alt="" src="/img/bg-img/home-2/care-shap.png">
              </div>
              <div class="care-card-img-content">
                <div class="care-img">
                  <img alt="" src="/img/bg-img/care-2.jpeg.jpg">
                </div>

                <div class="care-content-text">
                  <h4>Python趣味编程</h4>
                  <p>学习简单易懂的Python语言，制作小游戏、绘制有趣图案，让孩子轻松掌握编程技能</p>
                  <div class="care-count-info">
                    <p class="mb-0"><span>课时:</span> 约30课时</p>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- Single Card -->
          <div class="col-md-6 col-lg-4">
            <div class="single-care-card relative text-center wow fadeInLeft" data-wow-delay="1100ms"
                 style="visibility: visible; animation-delay: 1100ms; animation-name: fadeInLeft;">
              <div class="care-shape wow fadeInDown" data-wow-delay="1400ms"
                   style="visibility: visible; animation-delay: 1400ms; animation-name: fadeInDown;">
                <img alt="" src="/img/bg-img/home-2/care-shap.png">
              </div>
              <div class="care-card-img-content">
                <div class="care-img">
                  <img alt="" src="/img/bg-img/care-3.jpeg.jpg">
                </div>

                <div class="care-content-text">
                  <h4>机器人编程创客</h4>
                  <p>结合硬件设备，通过编程控制机器人完成各种任务，提升动手实践能力和创新思维</p>
                  <div class="care-count-info">
                    <p class="mb-0"><span>课时:</span> 约40课时</p>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    <div class="popular-cate-2-area bg-img bg-overlay relative" style="background-image: url(/img/bg-img/popular.png);">
      <div class="cate-2-shape wow fadeInRight" data-wow-delay="1200ms"
           style="visibility: visible; animation-delay: 1200ms; animation-name: fadeInRight;">
        <img alt="" src="/img/bg-img/home-2/shape-6.png">
      </div>
      <div class="container">
        <div class="row">
          <div class="col-lg-4">
            <div class="section-title-area cate-heading">
              <h6 class="wow fadeInDown" data-wow-delay="500ms"
                  style="visibility: visible; animation-delay: 500ms; animation-name: fadeInDown;">欢迎加入我们</h6>
              <h2 class="wow fadeInDown" data-wow-delay="700ms"
                  style="visibility: visible; animation-delay: 700ms; animation-name: fadeInDown;">
                加入少儿编程俱乐部，让孩子赢在起跑线</h2>
              <p class="mb-5 wow fadeInDown" data-wow-delay="900ms"
                 style="visibility: visible; animation-delay: 900ms; animation-name: fadeInDown;">
                现在加入会员，还送价值288元的新手大礼包，限时优惠活动
              </p>
              <a class="btn-1 wow fadeInDown" data-wow-delay="1100ms" href="#"
                 style="visibility: visible; animation-delay: 1100ms; animation-name: fadeInDown;">了解更多 <span
                  class="icon-right-arrow-11"></span></a>
            </div>
          </div>

          <div v-for="vip in vips" :key="vip.id" class="col-md-6 col-lg-4">
            <div :class="vip.colorClass" class="cate-price-card wow fadeInUp"
                 data-wow-delay="700ms" style="visibility: visible; animation-delay: 700ms; animation-name: fadeInUp;">
              <div class="cate-price-body">
                <h2>
                  {{ vip.name }} <br>
                  <span class="cate-price-title">￥{{ vip.price }} /</span>
                  <span class="month-desc">月</span>
                </h2>
                <h6>限{{ vip.limit }}个名额</h6>
                <ul>
                  <li v-for="(item, index) in vip.desc" :key="index">{{ item }}</li>
                </ul>

                <div class="price-btn-area">
                  <a class="price-btn" href="/course/vip">
                    立即购买 <span class="icon-right-arrow-11"></span></a>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    <div class="certificate-area relative">
      <!-- Shape -->
      <div class="gra-shape-1 wow fadeInDown" data-wow-delay="700ms"
           style="visibility: visible; animation-delay: 700ms; animation-name: fadeInDown;">
        <img alt="" src="/img/bg-img/home-2/shape-7.png">
      </div>
      <div class="gra-shape-2">
        <img alt="" src="/img/bg-img/home-2/shape-8.png">
      </div>
      <div class="gra-shape-3 wow fadeInRight" data-wow-delay="1000ms"
           style="visibility: visible; animation-delay: 1000ms; animation-name: fadeInRight;">
        <img alt="" src="/img/bg-img/home-2/shape-9.png">
      </div>
      <div class="gra-shape-4">
        <img alt="" src="/img/bg-img/home-2/shape-10.png">
      </div>
      <div class="container">
        <div class="row">
          <div class="col-lg-6">
            <div class="gra-cert-image-area relative">
              <div class="certi-img relative wow fadeInRight" data-wow-delay="500ms"
                   style="visibility: visible; animation-delay: 500ms; animation-name: fadeInRight;">
                <div class="gra-img-1 relative">
                  <img alt="" src="/img/bg-img/home-2/g-1.png">
                </div>
              </div>
              <div class="certi-img-2 wow fadeInLeft" data-wow-delay="700ms"
                   style="visibility: visible; animation-delay: 700ms; animation-name: fadeInLeft;">
                <div class="gra-img-2">
                  <img alt="" src="/img/bg-img/home-2/g-2.png">
                </div>
              </div>


            </div>
          </div>

          <div class="col-lg-6">
            <div class="certi-title-area wow fadeInRight" data-wow-delay="900ms"
                 style="visibility: visible; animation-delay: 900ms; animation-name: fadeInRight;">
              <h6 class="certi-sub-title"><span class="icon-open-book-1"></span> 教学保障</h6>
              <h2>专业教学，放心选择</h2>

              <!-- Single Card -->
              <div class="certi-single-card d-flex align-items-center">
                <div class="certi-border border--primary">
                  <div class="certi-icon bg--primary">
                    <img alt="" src="/img/bg-img/icons/g-1.png">
                  </div>
                </div>
                <div class="certi-card-info">
                  <h4>专业师资</h4>
                  <p>所有教师均具备计算机专业背景和丰富教学经验</p>
                </div>
              </div>

              <!-- Single Card -->
              <div class="certi-single-card d-flex align-items-center">
                <div class="certi-border border--second">
                  <div class="certi-icon bg--second">
                    <img alt="" src="/img/bg-img/icons/g-2.png">
                  </div>
                </div>
                <div class="certi-card-info">
                  <h4>因材施教</h4>
                  <p>根据每个孩子的特点制定个性化学习方案</p>
                </div>
              </div>

              <!-- Single Card -->
              <div class="certi-single-card d-flex align-items-center">
                <div class="certi-border border--navy">
                  <div class="certi-icon bg--navy">
                    <img alt="" src="/img/bg-img/icons/g-1.png">
                  </div>
                </div>
                <div class="certi-card-info">
                  <h4>效果保障</h4>
                  <p>不满意30天内无条件退款</p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="counter-area-home-2">
      <div class="counter-shape wow fadeInLeft" data-wow-delay="900ms"
           style="visibility: visible; animation-delay: 900ms; animation-name: fadeInLeft;">
        <img alt="" src="/img/bg-img/counter-shape.png">
      </div>
      <div class="container">
        <div class="row justify-content-center">
          <!-- Single card -->
          <div class="col-sm-6 col-lg-4">
            <div class="single-counter-2-card d-flex align-items-center wow fadeInDown" data-wow-delay="500ms"
                 style="visibility: visible; animation-delay: 500ms; animation-name: fadeInDown;">
              <!-- icon -->
              <div class="counter-2-icon">
                <span class="icon-ruler-combined-solid-1"></span>
              </div>
              <!-- text -->
              <div class="counter-2-text">
                <h2><span class="counter">50</span><span>+</span></h2>
                <p>专业课程</p>
              </div>
            </div>
          </div>

          <!-- Single card -->
          <div class="col-sm-6 col-lg-4">
            <div class="single-counter-2-card d-flex align-items-center wow fadeInDown" data-wow-delay="700ms"
                 style="visibility: visible; animation-delay: 700ms; animation-name: fadeInDown;">
              <!-- icon -->
              <div class="counter-2-icon">
                <span class="icon-book-solid-11"></span>
              </div>
              <!-- text -->
              <div class="counter-2-text">
                <h2><span class="counter">1000</span><span>+</span></h2>
                <p>满意学员</p>
              </div>
            </div>
          </div>

          <!-- Single card -->
          <div class="col-sm-6 col-lg-4">
            <div class="single-counter-2-card d-flex align-items-center wow fadeInDown" data-wow-delay="900ms"
                 style="visibility: visible; animation-delay: 900ms; animation-name: fadeInDown;">
              <!-- icon -->
              <div class="counter-2-icon">
                <span class="icon-ruler-combined-solid-1"></span>
              </div>
              <!-- text -->
              <div class="counter-2-text">
                <h2><span class="counter">98</span><span>%</span></h2>
                <p>家长推荐</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    <div class="portfolio-area">
      <!-- Shape -->
      <div class="gallery-curbe-shape">
        <img alt="" src="/img/bg-img/hero-2-shape.png">
      </div>
      <div class="g-shape-2 wow fadeInDown animated" data-wow-delay="700ms"
           style="visibility: visible; animation-delay: 700ms; animation-name: spin;">
        <img alt="" src="/img/bg-img/home-2/shape-20.png">
      </div>

      <div class="g-shape-3">
        <img alt="" src="/img/bg-img/home-2/shape-19.png">
      </div>

      <div class="g-shape-1 wow fadeInDown" data-wow-delay="700ms"
           style="visibility: visible; animation-delay: 700ms; animation-name: fadeInDown;">
        <img alt="" src="/img/bg-img/home-2/shape-18.png">
      </div>
      <div class="container">
        <div class="row justify-content-center">
          <!-- title -->
          <div class="col-lg-7">
            <div class="section-title-area text-center wow fadeInDown" data-wow-delay="500ms"
                 style="visibility: visible; animation-delay: 500ms; animation-name: fadeInDown;">
              <h6>学习成果展示</h6>
              <h2 class="mb-0">孩子们的作品</h2>
            </div>
          </div>
        </div>

        <div class="row g-4 g-lg-5 gallery-area" style="position: relative; height: 419.008px;">
          <!-- Card -->
          <div class="col-12 col-sm-6 col-lg-3" style="position: absolute; left: 0%; top: 0px;">
            <div class="portfolio-card border--pri-1">
              <div class="portfolio-image  wow fadeInUp" data-wow-delay="200ms" data-wow-duration="1000ms"
                   style="visibility: visible; animation-duration: 1000ms; animation-delay: 200ms; animation-name: fadeInUp;">
                <img alt="" src="/img/bg-img/home-2/p-1.png">

                <!-- Overlay Content -->
                <div class="overlay-content d-flex align-items-center justify-content-center">
                  <div class="text-center venobox-area">
                    <a class="venobox mb-3 vbox-item" data-gall="portfolio" data-maxwidth="800px"
                       href="img/bg-img/home-2/p-1.png">
                      <span class="icon-Arrow-1"></span>
                    </a>
                  </div>
                </div>
              </div>
            </div>

            <div class="portfolio-card border--pri-1 mt-20">
              <div class="portfolio-image wow fadeInUp" data-wow-delay="200ms" data-wow-duration="1000ms"
                   style="visibility: visible; animation-duration: 1000ms; animation-delay: 200ms; animation-name: fadeInUp;">
                <img alt="" src="/img/bg-img/home-2/p-2.png">

                <!-- Overlay Content -->
                <div class="overlay-content d-flex align-items-center justify-content-center">
                  <div class="text-center">
                    <a class="venobox mb-3 vbox-item" data-gall="portfolio" data-maxwidth="800px"
                       href="img/bg-img/home-2/p-2.png">
                      <span class="icon-Arrow-1"></span>
                    </a>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- Card -->
          <div class="col-12 col-sm-6 col-lg-3" style="position: absolute; left: 25%; top: 0px;">
            <div class="portfolio-card border--dark-1">
              <div class="portfolio-image wow fadeInUp" data-wow-delay="200ms" data-wow-duration="1000ms"
                   style="visibility: visible; animation-duration: 1000ms; animation-delay: 200ms; animation-name: fadeInUp;">
                <img alt="" src="/img/bg-img/home-2/p-3.png">

                <!-- Overlay Content -->
                <div class="overlay-content d-flex align-items-center justify-content-center">
                  <div class="text-center">
                    <a class="venobox mb-3 vbox-item" data-gall="portfolio" data-maxwidth="800px"
                       href="img/bg-img/home-2/p-3.png">
                      <span class="icon-Arrow-1"></span>
                    </a>
                  </div>
                </div>
              </div>
            </div>

            <div class="portfolio-card border--navy-1 mt-20">
              <div class="portfolio-image wow fadeInUp" data-wow-delay="200ms" data-wow-duration="1000ms"
                   style="visibility: visible; animation-duration: 1000ms; animation-delay: 200ms; animation-name: fadeInUp;">
                <img alt="" src="/img/bg-img/home-2/p-4.png">

                <!-- Overlay Content -->
                <div class="overlay-content d-flex align-items-center justify-content-center">
                  <div class="text-center">
                    <a class="venobox mb-3 vbox-item" data-gall="portfolio" data-maxwidth="800px"
                       href="img/bg-img/home-2/p-4.png">
                      <span class="icon-Arrow-1"></span>
                    </a>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- Card -->
          <div class="col-12 col-sm-6 col-lg-3" style="position: absolute; left: 50%; top: 0px;">
            <div class="portfolio-card border--pri-2">
              <div class="portfolio-image wow fadeInUp" data-wow-delay="200ms" data-wow-duration="1000ms"
                   style="visibility: visible; animation-duration: 1000ms; animation-delay: 200ms; animation-name: fadeInUp;">
                <img alt="" src="/img/bg-img/home-2/p-5.png">

                <!-- Overlay Content -->
                <div class="overlay-content d-flex align-items-center justify-content-center">
                  <div class="text-center">
                    <a class="venobox mb-3 vbox-item" data-gall="portfolio" data-maxwidth="800px"
                       href="img/bg-img/home-2/p-5.png">
                      <span class="icon-Arrow-1"></span>
                    </a>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- Card -->
          <div class="col-12 col-sm-6 col-lg-3" style="position: absolute; left: 75%; top: 0px;">
            <div class="portfolio-card border--pri-1">
              <div class="portfolio-image wow fadeInUp" data-wow-delay="200ms" data-wow-duration="1000ms"
                   style="visibility: visible; animation-duration: 1000ms; animation-delay: 200ms; animation-name: fadeInUp;">
                <img alt="" src="/img/bg-img/home-2/p-6.png">

                <!-- Overlay Content -->
                <div class="overlay-content d-flex align-items-center justify-content-center">
                  <div class="text-center">
                    <a class="venobox mb-3 vbox-item" data-gall="portfolio" data-maxwidth="800px"
                       href="img/bg-img/home-2/p-6.png">
                      <span class="icon-Arrow-1"></span>
                    </a>
                  </div>
                </div>
              </div>
            </div>

            <div class="portfolio-card border--navy-1 mt-20">
              <div class="portfolio-image wow fadeInUp" data-wow-delay="200ms" data-wow-duration="1000ms"
                   style="visibility: visible; animation-duration: 1000ms; animation-delay: 200ms; animation-name: fadeInUp;">
                <img alt="" src="/img/bg-img/home-2/p-7.png">

                <!-- Overlay Content -->
                <div class="overlay-content d-flex align-items-center justify-content-center">
                  <div class="text-center">
                    <a class="venobox mb-3 vbox-item" data-gall="portfolio" data-maxwidth="800px"
                       href="img/bg-img/home-2/p-7.png">
                      <span class="icon-Arrow-1"></span>
                    </a>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    <div class="upcoming-event-area relative">
      <!-- all shape img -->
      <div class="up-shape-1">
        <img alt="" src="/img/bg-img/home-2/shpe-11.png">
      </div>
      <div class="up-shape-2 wow fadeInUp" data-wow-delay="700ms"
           style="visibility: visible; animation-delay: 700ms; animation-name: fadeInUp;">
        <img alt="" src="/img/bg-img/home-2/shpe-12.png">
      </div>

      <div class="up-shape-3 wow fadeInUp" data-wow-delay="1500ms"
           style="visibility: visible; animation-delay: 1500ms; animation-name: fadeInUp;">
        <img alt="" src="/img/bg-img/home-2/shpe-13.png">
      </div>

      <div class="container">
        <div class="row justify-content-center">
          <!-- title -->
          <div class="col-lg-6">
            <div class="section-title-area text-center wow fadeInDown" data-wow-delay="500ms"
                 style="visibility: visible; animation-delay: 500ms; animation-name: fadeInDown;">
              <h6>精彩活动</h6>
              <h2 class="mb-0">近期活动安排</h2>
            </div>
          </div>
        </div>

        <div class="row align-items-end">
          <div class="col-md-5">
            <!-- Image -->
            <div class="event-image wow fadeInUp" data-wow-delay="700ms"
                 style="visibility: visible; animation-delay: 700ms; animation-name: fadeInUp;">
              <img alt="" src="/img/bg-img/event.png">
            </div>
          </div>

          <div class="col-md-1"></div>

          <div class="col-md-6">
            <div class="event-content-text">
              <!-- Single Card -->
              <div class="single-event-card d-flex align-items-center wow fadeInRight" data-wow-delay="900ms"
                   style="visibility: visible; animation-delay: 900ms; animation-name: fadeInRight;">
                <div class="event-price">
                  <h5>免费</h5>
                </div>
                <div class="event-card-content">
                  <p>年龄: 6-12岁 时间: 周六 9:00 - 11:00</p>
                  <h4>Scratch编程体验课</h4>
                </div>
              </div>

              <!-- Single Card -->
              <div class="single-event-card d-flex align-items-center wow fadeInRight" data-wow-delay="1100ms"
                   style="visibility: visible; animation-delay: 1100ms; animation-name: fadeInRight;">
                <div class="event-price">
                  <h5>￥50</h5>
                </div>
                <div class="event-card-content">
                  <p>年龄: 8-15岁 时间: 周日 14:00 - 16:00</p>
                  <h4>Python趣味编程竞赛</h4>
                </div>
              </div>

              <!-- Single Card -->
              <div class="single-event-card d-flex align-items-center wow fadeInRight" data-wow-delay="1300ms"
                   style="visibility: visible; animation-delay: 1300ms; animation-name: fadeInRight;">
                <div class="event-price">
                  <h5>￥80</h5>
                </div>
                <div class="event-card-content">
                  <p>年龄: 10-16岁 时间: 周六 15:00 - 17:00</p>
                  <h4>机器人编程挑战赛</h4>
                </div>
              </div>

              <!-- Single Card -->
              <div class="single-event-card d-flex align-items-center wow fadeInRight" data-wow-delay="1500ms"
                   style="visibility: hidden; animation-delay: 1500ms; animation-name: none;">
                <div class="event-price">
                  <h5>免费</h5>
                </div>
                <div class="event-card-content">
                  <p>亲子活动 时间: 周末</p>
                  <h4>家长开放日暨作品展示 </h4>
                </div>
              </div>

            </div>
          </div>
        </div>
      </div>
    </div>
    <div class="client-area-home-2 relative">
      <!-- Curbe shape -->
      <div class="client-curbe-shape">
        <img alt="" src="/img/bg-img/home-2/shape-14.png">
      </div>
      <div class="client-2-shape-1">
        <img alt="" src="/img/bg-img/home-4/shape-6.png">
      </div>
      <div class="container">
        <div class="row justify-content-center">
          <!-- title -->
          <div class="col-md-8 col-lg-7">
            <div class="section-title-area text-center  wow fadeInDown" data-wow-delay="500ms"
                 style="visibility: visible; animation-delay: 500ms; animation-name: fadeInDown;">
              <h6>家长评价</h6>
              <h2 class="mb-0">听听家长们怎么说</h2>
            </div>
          </div>
        </div>

        <div class="row">
          <!-- Image -->
          <div class="col-md-4">
            <div class="client-image-home-2 relative  wow fadeInLeft" data-wow-delay="700ms"
                 style="visibility: visible; animation-delay: 700ms; animation-name: fadeInLeft;">
              <img alt="" class="relative" src="/img/bg-img/home-2/client.jpeg.jpg">
              <div class="c-2-border-1"></div>
              <div class="c-2-border-2"></div>
              <div class="c-2-border-3"></div>
              <div class="c-2-border-4"></div>
              <div class="c-2-border-5"></div>
            </div>
          </div>

          <div class="col-lg-8">
            <div
                class="swiper client-active-2 wow fadeInRight swiper-initialized swiper-horizontal swiper-pointer-events swiper-backface-hidden"
                data-wow-delay="900ms"
                style="visibility: visible; animation-delay: 900ms; animation-name: fadeInRight;">
              <!-- If we need navigation buttons -->
              <div class="testimonials-3-navigation-wrapper position-relative">
                <div class="common-slider-navigation">
                  <button aria-controls="swiper-wrapper-bab3cf46d0795ae5" aria-label="Previous slide"
                          class="client-active-1-button-prev"
                          tabindex="0"><span class="icon-arrow-right"></span>
                  </button>
                  <button aria-controls="swiper-wrapper-bab3cf46d0795ae5" aria-label="Next slide"
                          class="client-active-1-button-next"
                          tabindex="0"><span class="icon-right"></span></button>
                </div>
              </div>
              <div id="swiper-wrapper-bab3cf46d0795ae5" aria-live="off" class="swiper-wrapper"
                   style="transition-duration: 3000ms; transform: translate3d(-1076px, 0px, 0px);">
                <div aria-label="1 / 1"
                     class="swiper-slide swiper-slide-duplicate swiper-slide-next swiper-slide-duplicate-prev"
                     data-swiper-slide-index="0" role="group"
                     style="width: 468px; margin-right: 70px;">
                  <div class="client-slider-home-2">

                    <!-- Single Slider -->
                    <div class="clinet-single-slider">
                      <div class="footer-icon-home-2">
                        <span class="icon-search-soli1d-1"></span>
                      </div>
                      <div class="client-info-meta-home-2">
                        <div class="client-img-rating-2">
                          <div class="clinet-rating">
                            <ul>
                              <li><span class="icon-star1"></span></li>
                              <li><span class="icon-star1"></span></li>
                              <li><span class="icon-star1"></span></li>
                              <li><span class="icon-star1"></span></li>
                              <li><span class="icon-star1"></span></li>
                            </ul>
                          </div>
                        </div>

                        <p>
                          "孩子在这里学习编程半年多了，从最初对电脑一窍不通到现在能独立完成小游戏制作，变化真的很大。老师们都很有耐心，会根据孩子的特点调整教学方式，非常感谢！"</p>
                        <!-- client info -->
                        <div class="client-footer d-flex align-items-end justify-content-between">
                          <div class="d-flex align-items-center">
                            <div class="user-icon">
                              <span class="icon-Frame"></span>
                            </div>
                            <div class="client-info">
                              <h4>李妈妈</h4>
                              <p>小学三年级家长</p>
                            </div>
                          </div>
                        </div>

                      </div>
                    </div>
                  </div>
                </div>
                <!-- single block -->
                <div aria-label="1 / 1"
                     class="swiper-slide swiper-slide-duplicate-active swiper-slide-prev swiper-slide-duplicate-next"
                     data-swiper-slide-index="0" role="group"
                     style="width: 468px; margin-right: 70px;">
                  <div class="client-slider-home-2">

                    <!-- Single Slider -->
                    <div class="clinet-single-slider">
                      <div class="footer-icon-home-2">
                        <span class="icon-search-soli1d-1"></span>
                      </div>
                      <div class="client-info-meta-home-2">
                        <div class="client-img-rating-2">
                          <div class="clinet-rating">
                            <ul>
                              <li><span class="icon-star1"></span></li>
                              <li><span class="icon-star1"></span></li>
                              <li><span class="icon-star1"></span></li>
                              <li><span class="icon-star1"></span></li>
                              <li><span class="icon-star1"></span></li>
                            </ul>
                          </div>
                        </div>

                        <p>
                          "我家孩子本来数学成绩一般，在这里学习编程后，逻辑思维明显提升了，现在数学成绩也进步了不少。课程设置很合理，既有理论又有实践，孩子每次都期待上课。"</p>
                        <!-- client info -->
                        <div class="client-footer d-flex align-items-end justify-content-between">
                          <div class="d-flex align-items-center">
                            <div class="user-icon">
                              <span class="icon-Frame"></span>
                            </div>
                            <div class="client-info">
                              <h4>张爸爸</h4>
                              <p>小学五年级家长</p>
                            </div>
                          </div>
                        </div>

                      </div>
                    </div>
                  </div>
                </div>
                <div aria-label="1 / 1"
                     class="swiper-slide swiper-slide-duplicate swiper-slide-active swiper-slide-duplicate-prev"
                     data-swiper-slide-index="0" role="group"
                     style="width: 468px; margin-right: 70px;">
                  <div class="client-slider-home-2">

                    <!-- Single Slider -->
                    <div class="clinet-single-slider">
                      <div class="footer-icon-home-2">
                        <span class="icon-search-soli1d-1"></span>
                      </div>
                      <div class="client-info-meta-home-2">
                        <div class="client-img-rating-2">
                          <div class="clinet-rating">
                            <ul>
                              <li><span class="icon-star1"></span></li>
                              <li><span class="icon-star1"></span></li>
                              <li><span class="icon-star1"></span></li>
                              <li><span class="icon-star1"></span></li>
                              <li><span class="icon-star1"></span></li>
                            </ul>
                          </div>
                        </div>

                        <p>
                          "孩子从小就喜欢捣鼓电子产品，来到这里后找到了兴趣方向。现在不仅能自己编小程序，还会教我和他爸爸一些简单的编程知识，感觉孩子长大了，很有成就感！"</p>
                        <!-- client info -->
                        <div class="client-footer d-flex align-items-end justify-content-between">
                          <div class="d-flex align-items-center">
                            <div class="user-icon">
                              <span class="icon-Frame"></span>
                            </div>
                            <div class="client-info">
                              <h4>王妈妈</h4>
                              <p>初中一年级家长</p>
                            </div>
                          </div>
                        </div>

                      </div>
                    </div>
                  </div>
                </div>
              </div>
              <span aria-atomic="true" aria-live="assertive" class="swiper-notification"></span></div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.three {
  background-color: #e8f4ff;
  border: 2px solid #409eff;
}
</style>
