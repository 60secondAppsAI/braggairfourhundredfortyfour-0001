import Vue from "vue";
import VueRouter from "vue-router";
import DefaultLayout from "@/layouts/DefaultLayout.vue";
import MyDashboard from  '@/pages/MyDashboard.vue';
import Bookings from  '@/pages/Bookings.vue';
import BookingDetail from  '@/pages/BookingDetail.vue';
import Payments from  '@/pages/Payments.vue';
import PaymentDetail from  '@/pages/PaymentDetail.vue';
import Reviews from  '@/pages/Reviews.vue';
import ReviewDetail from  '@/pages/ReviewDetail.vue';
import Rooms from  '@/pages/Rooms.vue';
import RoomDetail from  '@/pages/RoomDetail.vue';
import Propertys from  '@/pages/Propertys.vue';
import PropertyDetail from  '@/pages/PropertyDetail.vue';
import Amenitys from  '@/pages/Amenitys.vue';
import AmenityDetail from  '@/pages/AmenityDetail.vue';
import Guests from  '@/pages/Guests.vue';
import GuestDetail from  '@/pages/GuestDetail.vue';
import Hosts from  '@/pages/Hosts.vue';
import HostDetail from  '@/pages/HostDetail.vue';
import Users from  '@/pages/Users.vue';
import UserDetail from  '@/pages/UserDetail.vue';
import Locations from  '@/pages/Locations.vue';
import LocationDetail from  '@/pages/LocationDetail.vue';
import PropertyLocations from  '@/pages/PropertyLocations.vue';
import PropertyLocationDetail from  '@/pages/PropertyLocationDetail.vue';
import Discounts from  '@/pages/Discounts.vue';
import DiscountDetail from  '@/pages/DiscountDetail.vue';
import PropertyRules from  '@/pages/PropertyRules.vue';
import PropertyRuleDetail from  '@/pages/PropertyRuleDetail.vue';
import Messages from  '@/pages/Messages.vue';
import MessageDetail from  '@/pages/MessageDetail.vue';
import Complaints from  '@/pages/Complaints.vue';
import ComplaintDetail from  '@/pages/ComplaintDetail.vue';
import HostVerifications from  '@/pages/HostVerifications.vue';
import HostVerificationDetail from  '@/pages/HostVerificationDetail.vue';
import RoomPhotos from  '@/pages/RoomPhotos.vue';
import RoomPhotoDetail from  '@/pages/RoomPhotoDetail.vue';
import PropertyInsurances from  '@/pages/PropertyInsurances.vue';
import PropertyInsuranceDetail from  '@/pages/PropertyInsuranceDetail.vue';
import Notifications from  '@/pages/Notifications.vue';
import NotificationDetail from  '@/pages/NotificationDetail.vue';

Vue.use(VueRouter);

const routes = [
  {
    path: "/",
    name: "home",
    component: () => import("../views/HomeView.vue"),
											redirect: '/users',
											  },
  
  {
    path: '/mydashboard',
    name: 'MyDashboard',
    layout: DefaultLayout,
    component: MyDashboard,
    meta: { hideHeader: false },
  },
 

	{
		path: '/bookings',
		name: 'Bookings',
		layout: DefaultLayout,
		component: Bookings,
	},
	{
	    path: '/booking/:bookingId', 
	    name: 'BookingDetail',
		layout: DefaultLayout,
	    component: BookingDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/payments',
		name: 'Payments',
		layout: DefaultLayout,
		component: Payments,
	},
	{
	    path: '/payment/:paymentId', 
	    name: 'PaymentDetail',
		layout: DefaultLayout,
	    component: PaymentDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/reviews',
		name: 'Reviews',
		layout: DefaultLayout,
		component: Reviews,
	},
	{
	    path: '/review/:reviewId', 
	    name: 'ReviewDetail',
		layout: DefaultLayout,
	    component: ReviewDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/rooms',
		name: 'Rooms',
		layout: DefaultLayout,
		component: Rooms,
	},
	{
	    path: '/room/:roomId', 
	    name: 'RoomDetail',
		layout: DefaultLayout,
	    component: RoomDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/propertys',
		name: 'Propertys',
		layout: DefaultLayout,
		component: Propertys,
	},
	{
	    path: '/property/:propertyId', 
	    name: 'PropertyDetail',
		layout: DefaultLayout,
	    component: PropertyDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/amenitys',
		name: 'Amenitys',
		layout: DefaultLayout,
		component: Amenitys,
	},
	{
	    path: '/amenity/:amenityId', 
	    name: 'AmenityDetail',
		layout: DefaultLayout,
	    component: AmenityDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/guests',
		name: 'Guests',
		layout: DefaultLayout,
		component: Guests,
	},
	{
	    path: '/guest/:guestId', 
	    name: 'GuestDetail',
		layout: DefaultLayout,
	    component: GuestDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/hosts',
		name: 'Hosts',
		layout: DefaultLayout,
		component: Hosts,
	},
	{
	    path: '/host/:hostId', 
	    name: 'HostDetail',
		layout: DefaultLayout,
	    component: HostDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/users',
		name: 'Users',
		layout: DefaultLayout,
		component: Users,
	},
	{
	    path: '/user/:userId', 
	    name: 'UserDetail',
		layout: DefaultLayout,
	    component: UserDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/locations',
		name: 'Locations',
		layout: DefaultLayout,
		component: Locations,
	},
	{
	    path: '/location/:locationId', 
	    name: 'LocationDetail',
		layout: DefaultLayout,
	    component: LocationDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/propertyLocations',
		name: 'PropertyLocations',
		layout: DefaultLayout,
		component: PropertyLocations,
	},
	{
	    path: '/propertyLocation/:propertyLocationId', 
	    name: 'PropertyLocationDetail',
		layout: DefaultLayout,
	    component: PropertyLocationDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/discounts',
		name: 'Discounts',
		layout: DefaultLayout,
		component: Discounts,
	},
	{
	    path: '/discount/:discountId', 
	    name: 'DiscountDetail',
		layout: DefaultLayout,
	    component: DiscountDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/propertyRules',
		name: 'PropertyRules',
		layout: DefaultLayout,
		component: PropertyRules,
	},
	{
	    path: '/propertyRule/:propertyRuleId', 
	    name: 'PropertyRuleDetail',
		layout: DefaultLayout,
	    component: PropertyRuleDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/messages',
		name: 'Messages',
		layout: DefaultLayout,
		component: Messages,
	},
	{
	    path: '/message/:messageId', 
	    name: 'MessageDetail',
		layout: DefaultLayout,
	    component: MessageDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/complaints',
		name: 'Complaints',
		layout: DefaultLayout,
		component: Complaints,
	},
	{
	    path: '/complaint/:complaintId', 
	    name: 'ComplaintDetail',
		layout: DefaultLayout,
	    component: ComplaintDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/hostVerifications',
		name: 'HostVerifications',
		layout: DefaultLayout,
		component: HostVerifications,
	},
	{
	    path: '/hostVerification/:hostVerificationId', 
	    name: 'HostVerificationDetail',
		layout: DefaultLayout,
	    component: HostVerificationDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/roomPhotos',
		name: 'RoomPhotos',
		layout: DefaultLayout,
		component: RoomPhotos,
	},
	{
	    path: '/roomPhoto/:roomPhotoId', 
	    name: 'RoomPhotoDetail',
		layout: DefaultLayout,
	    component: RoomPhotoDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/propertyInsurances',
		name: 'PropertyInsurances',
		layout: DefaultLayout,
		component: PropertyInsurances,
	},
	{
	    path: '/propertyInsurance/:propertyInsuranceId', 
	    name: 'PropertyInsuranceDetail',
		layout: DefaultLayout,
	    component: PropertyInsuranceDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/notifications',
		name: 'Notifications',
		layout: DefaultLayout,
		component: Notifications,
	},
	{
	    path: '/notification/:notificationId', 
	    name: 'NotificationDetail',
		layout: DefaultLayout,
	    component: NotificationDetail,
	    props: true // Pass route params as props to the component
  	},
];

const router = new VueRouter({
  mode: "hash",
  base: process.env.BASE_URL,
  routes,
});

export default router;
