import { createRouter, createWebHashHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import Bookings from '../components/Bookings.vue';
import BookingDetail from '../components/BookingDetail.vue';
import Customers from '../components/Customers.vue';
import CustomerDetail from '../components/CustomerDetail.vue';
import Rooms from '../components/Rooms.vue';
import RoomDetail from '../components/RoomDetail.vue';
import Payments from '../components/Payments.vue';
import PaymentDetail from '../components/PaymentDetail.vue';
import Hotels from '../components/Hotels.vue';
import HotelDetail from '../components/HotelDetail.vue';
import Staffs from '../components/Staffs.vue';
import StaffDetail from '../components/StaffDetail.vue';
import Services from '../components/Services.vue';
import ServiceDetail from '../components/ServiceDetail.vue';
import Facilitys from '../components/Facilitys.vue';
import FacilityDetail from '../components/FacilityDetail.vue';
import Reviews from '../components/Reviews.vue';
import ReviewDetail from '../components/ReviewDetail.vue';
import Events from '../components/Events.vue';
import EventDetail from '../components/EventDetail.vue';
import CheckIns from '../components/CheckIns.vue';
import CheckInDetail from '../components/CheckInDetail.vue';
import CheckOuts from '../components/CheckOuts.vue';
import CheckOutDetail from '../components/CheckOutDetail.vue';
import Guests from '../components/Guests.vue';
import GuestDetail from '../components/GuestDetail.vue';
import Amenitys from '../components/Amenitys.vue';
import AmenityDetail from '../components/AmenityDetail.vue';
import Inventorys from '../components/Inventorys.vue';
import InventoryDetail from '../components/InventoryDetail.vue';
import Suppliers from '../components/Suppliers.vue';
import SupplierDetail from '../components/SupplierDetail.vue';
import LoyaltyPrograms from '../components/LoyaltyPrograms.vue';
import LoyaltyProgramDetail from '../components/LoyaltyProgramDetail.vue';
import Notifications from '../components/Notifications.vue';
import NotificationDetail from '../components/NotificationDetail.vue';
import Transportations from '../components/Transportations.vue';
import TransportationDetail from '../components/TransportationDetail.vue';
import ReservationComments from '../components/ReservationComments.vue';
import ReservationCommentDetail from '../components/ReservationCommentDetail.vue';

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
    path: '/customers',
    name: 'Customers',
    component: Customers
  },
  {
    path: '/customer/:id',
    name: 'CustomerDetail',
    component: CustomerDetail,
    props: true
  },
  {
    path: '/rooms',
    name: 'Rooms',
    component: Rooms
  },
  {
    path: '/room/:id',
    name: 'RoomDetail',
    component: RoomDetail,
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
    path: '/hotels',
    name: 'Hotels',
    component: Hotels
  },
  {
    path: '/hotel/:id',
    name: 'HotelDetail',
    component: HotelDetail,
    props: true
  },
  {
    path: '/staffs',
    name: 'Staffs',
    component: Staffs
  },
  {
    path: '/staff/:id',
    name: 'StaffDetail',
    component: StaffDetail,
    props: true
  },
  {
    path: '/services',
    name: 'Services',
    component: Services
  },
  {
    path: '/service/:id',
    name: 'ServiceDetail',
    component: ServiceDetail,
    props: true
  },
  {
    path: '/facilitys',
    name: 'Facilitys',
    component: Facilitys
  },
  {
    path: '/facility/:id',
    name: 'FacilityDetail',
    component: FacilityDetail,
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
    path: '/events',
    name: 'Events',
    component: Events
  },
  {
    path: '/event/:id',
    name: 'EventDetail',
    component: EventDetail,
    props: true
  },
  {
    path: '/checkIns',
    name: 'CheckIns',
    component: CheckIns
  },
  {
    path: '/checkIn/:id',
    name: 'CheckInDetail',
    component: CheckInDetail,
    props: true
  },
  {
    path: '/checkOuts',
    name: 'CheckOuts',
    component: CheckOuts
  },
  {
    path: '/checkOut/:id',
    name: 'CheckOutDetail',
    component: CheckOutDetail,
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
    path: '/inventorys',
    name: 'Inventorys',
    component: Inventorys
  },
  {
    path: '/inventory/:id',
    name: 'InventoryDetail',
    component: InventoryDetail,
    props: true
  },
  {
    path: '/suppliers',
    name: 'Suppliers',
    component: Suppliers
  },
  {
    path: '/supplier/:id',
    name: 'SupplierDetail',
    component: SupplierDetail,
    props: true
  },
  {
    path: '/loyaltyPrograms',
    name: 'LoyaltyPrograms',
    component: LoyaltyPrograms
  },
  {
    path: '/loyaltyProgram/:id',
    name: 'LoyaltyProgramDetail',
    component: LoyaltyProgramDetail,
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
    path: '/transportations',
    name: 'Transportations',
    component: Transportations
  },
  {
    path: '/transportation/:id',
    name: 'TransportationDetail',
    component: TransportationDetail,
    props: true
  },
  {
    path: '/reservationComments',
    name: 'ReservationComments',
    component: ReservationComments
  },
  {
    path: '/reservationComment/:id',
    name: 'ReservationCommentDetail',
    component: ReservationCommentDetail,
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
  history: createWebHashHistory(import.meta.env.BASE_URL),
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
