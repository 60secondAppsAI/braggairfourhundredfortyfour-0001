
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Property Locations</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalPropertyLocations = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalPropertyLocations">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add PropertyLocation</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="PropertyLocationId" type="text" placeholder="Enter PropertyLocationId" v-model="propertyLocationToAdd.propertyLocationId"></base-input>
  <base-input label="PropertyId" type="text" placeholder="Enter PropertyId" v-model="propertyLocationToAdd.propertyId"></base-input>
  <base-input label="LocationId" type="text" placeholder="Enter LocationId" v-model="propertyLocationToAdd.locationId"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">PropertyLocations</span>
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
            <a-table :columns="columnsBound" :data-source="propertyLocations" :row-key="record => record.PropertyLocationId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="propertyLocationId" slot-scope="dataIndex">
	              	<router-link  :to="`/propertyLocation/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <PropertyLocationPictureView :propertyLocations="propertyLocations" />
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
import PropertyLocationService from "../services/PropertyLocationService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import PropertyLocationPictureView from './PropertyLocationPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const propertyLocationsColumns = [
  "propertyLocationId",
  "propertyLocationId"
]

export default {
  props: {
    propertyLocations: {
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
    PropertyLocationPictureView
  },

  data() {
    return {
      modalPropertyLocations: false,
        isTableView: false,

      columns: [
        {
          title: 'Property Location Id',
		dataIndex: 'propertyLocationId',
          visible: true,
          scopedSlots: { customRender: 'propertyLocationId' },
          sorter: true
          //sorter: (a, b) => a.propertyLocationId - b.propertyLocationId,
          //sorter: (a, b) => a.propertyLocationId.localeCompare(b.propertyLocationId),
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
          title: 'Location Id',
		dataIndex: 'locationId',
          visible: true,
          scopedSlots: { customRender: 'locationId' },
          sorter: true
          //sorter: (a, b) => a.locationId - b.locationId,
          //sorter: (a, b) => a.locationId.localeCompare(b.locationId),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} propertyLocations`,
			},

			propertyLocations: [],
			propertyLocationToAdd: {},

			propertyLocationsTable: {
				columns: [...propertyLocationsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'propertyLocationId',           // Column to sort by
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
			this.$root.$emit('searchQueryForPropertyLocationsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderPropertyLocationsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let propertyLocationsTableData = [];
			for (let i = 0; i < this.propertyLocations.length; i++) {
				propertyLocationsTableData.push({
					id: i,
					propertyLocationId: this.propertyLocations[i].propertyLocationId,
					propertyLocationId: this.propertyLocations[i].propertyLocationId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-property-locations', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalPropertyLocations = false;
	
	      const currentDate = new Date().getTime();
	      this.propertyLocationToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.propertyLocationToAdd);
	      console.log(jsonData);
	      
	      const res = await PropertyLocationService.addPropertyLocation(jsonData);
	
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
	    this.renderPropertyLocationsTable();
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

.propertyLocation-link {
	color: #11ba81;
}

</style>
