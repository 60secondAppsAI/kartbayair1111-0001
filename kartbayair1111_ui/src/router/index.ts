import { createRouter, createWebHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import Listings from '../components/Listings.vue';
import ListingDetail from '../components/ListingDetail.vue';
import Hosts from '../components/Hosts.vue';
import HostDetail from '../components/HostDetail.vue';
import Guests from '../components/Guests.vue';
import GuestDetail from '../components/GuestDetail.vue';
import Reservations from '../components/Reservations.vue';
import ReservationDetail from '../components/ReservationDetail.vue';
import Payments from '../components/Payments.vue';
import PaymentDetail from '../components/PaymentDetail.vue';
import Reviews from '../components/Reviews.vue';
import ReviewDetail from '../components/ReviewDetail.vue';
import Locations from '../components/Locations.vue';
import LocationDetail from '../components/LocationDetail.vue';
import Amenitys from '../components/Amenitys.vue';
import AmenityDetail from '../components/AmenityDetail.vue';
import PropertyTypes from '../components/PropertyTypes.vue';
import PropertyTypeDetail from '../components/PropertyTypeDetail.vue';
import Avatars from '../components/Avatars.vue';
import AvatarDetail from '../components/AvatarDetail.vue';
import Calendars from '../components/Calendars.vue';
import CalendarDetail from '../components/CalendarDetail.vue';
import Messages from '../components/Messages.vue';
import MessageDetail from '../components/MessageDetail.vue';
import Users from '../components/Users.vue';
import UserDetail from '../components/UserDetail.vue';
import Wishlists from '../components/Wishlists.vue';
import WishlistDetail from '../components/WishlistDetail.vue';
import HostVerifications from '../components/HostVerifications.vue';
import HostVerificationDetail from '../components/HostVerificationDetail.vue';
import Discounts from '../components/Discounts.vue';
import DiscountDetail from '../components/DiscountDetail.vue';
import ListingImages from '../components/ListingImages.vue';
import ListingImageDetail from '../components/ListingImageDetail.vue';
import CleaningFees from '../components/CleaningFees.vue';
import CleaningFeeDetail from '../components/CleaningFeeDetail.vue';
import Accounts from '../components/Accounts.vue';
import AccountDetail from '../components/AccountDetail.vue';
import CancellationPolicys from '../components/CancellationPolicys.vue';
import CancellationPolicyDetail from '../components/CancellationPolicyDetail.vue';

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
    path: '/listings',
    name: 'Listings',
    component: Listings
  },
  {
    path: '/listing/:id',
    name: 'ListingDetail',
    component: ListingDetail,
    props: true
  },
  {
    path: '/hosts',
    name: 'Hosts',
    component: Hosts
  },
  {
    path: '/host/:id',
    name: 'HostDetail',
    component: HostDetail,
    props: true
  },
  {
    path: '/guests',
    name: 'Guests',
    component: Guests
  },
  {
    path: '/guest/:id',
    name: 'GuestDetail',
    component: GuestDetail,
    props: true
  },
  {
    path: '/reservations',
    name: 'Reservations',
    component: Reservations
  },
  {
    path: '/reservation/:id',
    name: 'ReservationDetail',
    component: ReservationDetail,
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
    path: '/locations',
    name: 'Locations',
    component: Locations
  },
  {
    path: '/location/:id',
    name: 'LocationDetail',
    component: LocationDetail,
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
    path: '/propertyTypes',
    name: 'PropertyTypes',
    component: PropertyTypes
  },
  {
    path: '/propertyType/:id',
    name: 'PropertyTypeDetail',
    component: PropertyTypeDetail,
    props: true
  },
  {
    path: '/avatars',
    name: 'Avatars',
    component: Avatars
  },
  {
    path: '/avatar/:id',
    name: 'AvatarDetail',
    component: AvatarDetail,
    props: true
  },
  {
    path: '/calendars',
    name: 'Calendars',
    component: Calendars
  },
  {
    path: '/calendar/:id',
    name: 'CalendarDetail',
    component: CalendarDetail,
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
    path: '/hostVerifications',
    name: 'HostVerifications',
    component: HostVerifications
  },
  {
    path: '/hostVerification/:id',
    name: 'HostVerificationDetail',
    component: HostVerificationDetail,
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
    path: '/listingImages',
    name: 'ListingImages',
    component: ListingImages
  },
  {
    path: '/listingImage/:id',
    name: 'ListingImageDetail',
    component: ListingImageDetail,
    props: true
  },
  {
    path: '/cleaningFees',
    name: 'CleaningFees',
    component: CleaningFees
  },
  {
    path: '/cleaningFee/:id',
    name: 'CleaningFeeDetail',
    component: CleaningFeeDetail,
    props: true
  },
  {
    path: '/accounts',
    name: 'Accounts',
    component: Accounts
  },
  {
    path: '/account/:id',
    name: 'AccountDetail',
    component: AccountDetail,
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
