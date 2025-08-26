
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Room Photos</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalRoomPhotos = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalRoomPhotos">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add RoomPhoto</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="RoomPhotoId" type="text" placeholder="Enter RoomPhotoId" v-model="roomPhotoToAdd.roomPhotoId"></base-input>
  <base-input label="RoomId" type="text" placeholder="Enter RoomId" v-model="roomPhotoToAdd.roomId"></base-input>
  <base-input label="PhotoUrl" type="text" placeholder="Enter PhotoUrl" v-model="roomPhotoToAdd.photoUrl"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">RoomPhotos</span>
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
            <a-table :columns="columnsBound" :data-source="roomPhotos" :row-key="record => record.RoomPhotoId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="roomPhotoId" slot-scope="dataIndex">
	              	<router-link  :to="`/roomPhoto/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <RoomPhotoPictureView :roomPhotos="roomPhotos" />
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
import RoomPhotoService from "../services/RoomPhotoService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import RoomPhotoPictureView from './RoomPhotoPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const roomPhotosColumns = [
  "roomPhotoId",
  "roomPhotoId"
]

export default {
  props: {
    roomPhotos: {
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
    RoomPhotoPictureView
  },

  data() {
    return {
      modalRoomPhotos: false,
        isTableView: false,

      columns: [
        {
          title: 'Room Photo Id',
		dataIndex: 'roomPhotoId',
          visible: true,
          scopedSlots: { customRender: 'roomPhotoId' },
          sorter: true
          //sorter: (a, b) => a.roomPhotoId - b.roomPhotoId,
          //sorter: (a, b) => a.roomPhotoId.localeCompare(b.roomPhotoId),
        },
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
          title: 'Photo Url',
		dataIndex: 'photoUrl',
          visible: true,
          scopedSlots: { customRender: 'photoUrl' },
          sorter: true
          //sorter: (a, b) => a.photoUrl - b.photoUrl,
          //sorter: (a, b) => a.photoUrl.localeCompare(b.photoUrl),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} roomPhotos`,
			},

			roomPhotos: [],
			roomPhotoToAdd: {},

			roomPhotosTable: {
				columns: [...roomPhotosColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'roomPhotoId',           // Column to sort by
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
			this.$root.$emit('searchQueryForRoomPhotosChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderRoomPhotosTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let roomPhotosTableData = [];
			for (let i = 0; i < this.roomPhotos.length; i++) {
				roomPhotosTableData.push({
					id: i,
					roomPhotoId: this.roomPhotos[i].roomPhotoId,
					roomPhotoId: this.roomPhotos[i].roomPhotoId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-room-photos', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalRoomPhotos = false;
	
	      const currentDate = new Date().getTime();
	      this.roomPhotoToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.roomPhotoToAdd);
	      console.log(jsonData);
	      
	      const res = await RoomPhotoService.addRoomPhoto(jsonData);
	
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
	    this.renderRoomPhotosTable();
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

.roomPhoto-link {
	color: #11ba81;
}

</style>
