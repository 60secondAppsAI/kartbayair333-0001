import { createRouter, createWebHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import Propertys from '../components/Propertys.vue';
import PropertyDetail from '../components/PropertyDetail.vue';
import Users from '../components/Users.vue';
import UserDetail from '../components/UserDetail.vue';
import Bookings from '../components/Bookings.vue';
import BookingDetail from '../components/BookingDetail.vue';
import Reviews from '../components/Reviews.vue';
import ReviewDetail from '../components/ReviewDetail.vue';
import Amenitys from '../components/Amenitys.vue';
import AmenityDetail from '../components/AmenityDetail.vue';
import Payments from '../components/Payments.vue';
import PaymentDetail from '../components/PaymentDetail.vue';
import Messages from '../components/Messages.vue';
import MessageDetail from '../components/MessageDetail.vue';
import Inquirys from '../components/Inquirys.vue';
import InquiryDetail from '../components/InquiryDetail.vue';
import Wishlists from '../components/Wishlists.vue';
import WishlistDetail from '../components/WishlistDetail.vue';
import Transactions from '../components/Transactions.vue';
import TransactionDetail from '../components/TransactionDetail.vue';
import Discounts from '../components/Discounts.vue';
import DiscountDetail from '../components/DiscountDetail.vue';
import Notifications from '../components/Notifications.vue';
import NotificationDetail from '../components/NotificationDetail.vue';
import HostProfiles from '../components/HostProfiles.vue';
import HostProfileDetail from '../components/HostProfileDetail.vue';
import GuestProfiles from '../components/GuestProfiles.vue';
import GuestProfileDetail from '../components/GuestProfileDetail.vue';
import PropertyImages from '../components/PropertyImages.vue';
import PropertyImageDetail from '../components/PropertyImageDetail.vue';
import CancellationPolicys from '../components/CancellationPolicys.vue';
import CancellationPolicyDetail from '../components/CancellationPolicyDetail.vue';
import GuestReviews from '../components/GuestReviews.vue';
import GuestReviewDetail from '../components/GuestReviewDetail.vue';
import HostReviews from '../components/HostReviews.vue';
import HostReviewDetail from '../components/HostReviewDetail.vue';
import Activitys from '../components/Activitys.vue';
import ActivityDetail from '../components/ActivityDetail.vue';
import NearbyAttractions from '../components/NearbyAttractions.vue';
import NearbyAttractionDetail from '../components/NearbyAttractionDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/propertys',
    name: 'Propertys',
    component: Propertys
  },
  {
    path: '/property/:id',
    name: 'PropertyDetail',
    component: PropertyDetail,
    props: true
  },
  {
    path: '/users',
    name: 'Users',
    component: Users
  },
  {
    path: '/user/:id',
    name: 'UserDetail',
    component: UserDetail,
    props: true
  },
  {
    path: '/bookings',
    name: 'Bookings',
    component: Bookings
  },
  {
    path: '/booking/:id',
    name: 'BookingDetail',
    component: BookingDetail,
    props: true
  },
  {
    path: '/reviews',
    name: 'Reviews',
    component: Reviews
  },
  {
    path: '/review/:id',
    name: 'ReviewDetail',
    component: ReviewDetail,
    props: true
  },
  {
    path: '/amenitys',
    name: 'Amenitys',
    component: Amenitys
  },
  {
    path: '/amenity/:id',
    name: 'AmenityDetail',
    component: AmenityDetail,
    props: true
  },
  {
    path: '/payments',
    name: 'Payments',
    component: Payments
  },
  {
    path: '/payment/:id',
    name: 'PaymentDetail',
    component: PaymentDetail,
    props: true
  },
  {
    path: '/messages',
    name: 'Messages',
    component: Messages
  },
  {
    path: '/message/:id',
    name: 'MessageDetail',
    component: MessageDetail,
    props: true
  },
  {
    path: '/inquirys',
    name: 'Inquirys',
    component: Inquirys
  },
  {
    path: '/inquiry/:id',
    name: 'InquiryDetail',
    component: InquiryDetail,
    props: true
  },
  {
    path: '/wishlists',
    name: 'Wishlists',
    component: Wishlists
  },
  {
    path: '/wishlist/:id',
    name: 'WishlistDetail',
    component: WishlistDetail,
    props: true
  },
  {
    path: '/transactions',
    name: 'Transactions',
    component: Transactions
  },
  {
    path: '/transaction/:id',
    name: 'TransactionDetail',
    component: TransactionDetail,
    props: true
  },
  {
    path: '/discounts',
    name: 'Discounts',
    component: Discounts
  },
  {
    path: '/discount/:id',
    name: 'DiscountDetail',
    component: DiscountDetail,
    props: true
  },
  {
    path: '/notifications',
    name: 'Notifications',
    component: Notifications
  },
  {
    path: '/notification/:id',
    name: 'NotificationDetail',
    component: NotificationDetail,
    props: true
  },
  {
    path: '/hostProfiles',
    name: 'HostProfiles',
    component: HostProfiles
  },
  {
    path: '/hostProfile/:id',
    name: 'HostProfileDetail',
    component: HostProfileDetail,
    props: true
  },
  {
    path: '/guestProfiles',
    name: 'GuestProfiles',
    component: GuestProfiles
  },
  {
    path: '/guestProfile/:id',
    name: 'GuestProfileDetail',
    component: GuestProfileDetail,
    props: true
  },
  {
    path: '/propertyImages',
    name: 'PropertyImages',
    component: PropertyImages
  },
  {
    path: '/propertyImage/:id',
    name: 'PropertyImageDetail',
    component: PropertyImageDetail,
    props: true
  },
  {
    path: '/cancellationPolicys',
    name: 'CancellationPolicys',
    component: CancellationPolicys
  },
  {
    path: '/cancellationPolicy/:id',
    name: 'CancellationPolicyDetail',
    component: CancellationPolicyDetail,
    props: true
  },
  {
    path: '/guestReviews',
    name: 'GuestReviews',
    component: GuestReviews
  },
  {
    path: '/guestReview/:id',
    name: 'GuestReviewDetail',
    component: GuestReviewDetail,
    props: true
  },
  {
    path: '/hostReviews',
    name: 'HostReviews',
    component: HostReviews
  },
  {
    path: '/hostReview/:id',
    name: 'HostReviewDetail',
    component: HostReviewDetail,
    props: true
  },
  {
    path: '/activitys',
    name: 'Activitys',
    component: Activitys
  },
  {
    path: '/activity/:id',
    name: 'ActivityDetail',
    component: ActivityDetail,
    props: true
  },
  {
    path: '/nearbyAttractions',
    name: 'NearbyAttractions',
    component: NearbyAttractions
  },
  {
    path: '/nearbyAttraction/:id',
    name: 'NearbyAttractionDetail',
    component: NearbyAttractionDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
