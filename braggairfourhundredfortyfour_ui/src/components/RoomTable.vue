
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Rooms</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalRooms = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalRooms">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Room</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="AvailabilityStatus" type="text" placeholder="Enter AvailabilityStatus" v-model="roomToAdd.availabilityStatus"></base-input>
  <base-input label="PricePerNight" type="text" placeholder="Enter PricePerNight" v-model="roomToAdd.pricePerNight"></base-input>
  <base-input label="RoomType" type="text" placeholder="Enter RoomType" v-model="roomToAdd.roomType"></base-input>
  <base-input label="PropertyId" type="text" placeholder="Enter PropertyId" v-model="roomToAdd.propertyId"></base-input>
  <base-input label="RoomId" type="text" placeholder="Enter RoomId" v-model="roomToAdd.roomId"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Rooms</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="rooms" :row-key="record => record.RoomId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="roomId" slot-scope="dataIndex">
	              	<router-link  :to="`/room/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <RoomPictureView :rooms="rooms" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import RoomService from "../services/RoomService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import RoomPictureView from './RoomPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const roomsColumns = [
  "roomId",
  "roomId"
]

export default {
  props: {
    rooms: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    RoomPictureView
  },

  data() {
    return {
      modalRooms: false,
        isTableView: false,

      columns: [
        {
          title: 'Room Id',
		dataIndex: 'roomId',
          visible: true,
          scopedSlots: { customRender: 'roomId' },
          sorter: true
          //sorter: (a, b) => a.roomId - b.roomId,
          //sorter: (a, b) => a.roomId.localeCompare(b.roomId),
        },
        {
          title: 'Property Id',
		dataIndex: 'propertyId',
          visible: true,
          scopedSlots: { customRender: 'propertyId' },
          sorter: true
          //sorter: (a, b) => a.propertyId - b.propertyId,
          //sorter: (a, b) => a.propertyId.localeCompare(b.propertyId),
        },
        {
          title: 'Room Type',
		dataIndex: 'roomType',
          visible: true,
          scopedSlots: { customRender: 'roomType' },
          sorter: true
          //sorter: (a, b) => a.roomType - b.roomType,
          //sorter: (a, b) => a.roomType.localeCompare(b.roomType),
        },
        {
          title: 'Price Per Night',
		dataIndex: 'pricePerNight',
          visible: true,
          scopedSlots: { customRender: 'pricePerNight' },
          sorter: true
          //sorter: (a, b) => a.pricePerNight - b.pricePerNight,
          //sorter: (a, b) => a.pricePerNight.localeCompare(b.pricePerNight),
        },
        {
          title: 'Availability Status',
		dataIndex: 'availabilityStatus',
          visible: true,
          scopedSlots: { customRender: 'availabilityStatus' },
          sorter: true
          //sorter: (a, b) => a.availabilityStatus - b.availabilityStatus,
          //sorter: (a, b) => a.availabilityStatus.localeCompare(b.availabilityStatus),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} rooms`,
			},

			rooms: [],
			roomToAdd: {},

			roomsTable: {
				columns: [...roomsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'roomId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForRoomsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderRoomsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let roomsTableData = [];
			for (let i = 0; i < this.rooms.length; i++) {
				roomsTableData.push({
					id: i,
					roomId: this.rooms[i].roomId,
					roomId: this.rooms[i].roomId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-rooms', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToBookingDetail(id) {
	      this.$router.push({ name: 'BookingDetail', params: { bookingId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToRoomDetail(id) {
	      this.$router.push({ name: 'RoomDetail', params: { roomId: id.toString() }})
	    },
	    routingToPropertyDetail(id) {
	      this.$router.push({ name: 'PropertyDetail', params: { propertyId: id.toString() }})
	    },
	    routingToAmenityDetail(id) {
	      this.$router.push({ name: 'AmenityDetail', params: { amenityId: id.toString() }})
	    },
	    routingToGuestDetail(id) {
	      this.$router.push({ name: 'GuestDetail', params: { guestId: id.toString() }})
	    },
	    routingToHostDetail(id) {
	      this.$router.push({ name: 'HostDetail', params: { hostId: id.toString() }})
	    },
	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToLocationDetail(id) {
	      this.$router.push({ name: 'LocationDetail', params: { locationId: id.toString() }})
	    },
	    routingToPropertyLocationDetail(id) {
	      this.$router.push({ name: 'PropertyLocationDetail', params: { propertyLocationId: id.toString() }})
	    },
	    routingToDiscountDetail(id) {
	      this.$router.push({ name: 'DiscountDetail', params: { discountId: id.toString() }})
	    },
	    routingToPropertyRuleDetail(id) {
	      this.$router.push({ name: 'PropertyRuleDetail', params: { propertyRuleId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToComplaintDetail(id) {
	      this.$router.push({ name: 'ComplaintDetail', params: { complaintId: id.toString() }})
	    },
	    routingToHostVerificationDetail(id) {
	      this.$router.push({ name: 'HostVerificationDetail', params: { hostVerificationId: id.toString() }})
	    },
	    routingToRoomPhotoDetail(id) {
	      this.$router.push({ name: 'RoomPhotoDetail', params: { roomPhotoId: id.toString() }})
	    },
	    routingToPropertyInsuranceDetail(id) {
	      this.$router.push({ name: 'PropertyInsuranceDetail', params: { propertyInsuranceId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalRooms = false;
	
	      const currentDate = new Date().getTime();
	      this.roomToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.roomToAdd);
	      console.log(jsonData);
	      
	      const res = await RoomService.addRoom(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderRoomsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.room-link {
	color: #11ba81;
}

</style>
